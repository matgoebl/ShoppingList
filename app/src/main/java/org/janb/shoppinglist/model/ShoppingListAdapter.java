package org.janb.shoppinglist.model;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import org.janb.shoppinglist.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ShoppingListAdapter extends ArrayAdapter<ShoppingListItem> {
    private Context context;
    Boolean hideChecked;
    private final List<ShoppingListItem> allItems;
    // The items shown: allItems narrowed down by the search filter.
    private final List<ShoppingListItem> shownItems = new ArrayList<>();
    private String filter = "";

    public ShoppingListAdapter(Context context, List<ShoppingListItem> items, Boolean hideChecked) {
        super(context, android.R.layout.simple_list_item_1, items);
        this.context = context;
        this.hideChecked = hideChecked;
        this.allItems = items;
        applyFilter();
    }

    private class ViewHolder{
        TextView titleText;
        TextView countText;
        View checkLine;
    }

    public void setHideChecked(Boolean hideChecked) {
        this.hideChecked = hideChecked;
    }

    /** Sets the search text; call notifyDataSetChanged() afterwards. */
    public void setFilter(String filter) {
        this.filter = filter == null ? "" : filter.toLowerCase(Locale.getDefault());
    }

    public boolean isFiltering() {
        return !filter.isEmpty();
    }

    public static boolean isSeparator(ShoppingListItem item) {
        return item.getItemTitle().contains("***");
    }

    /** The title as shown: separators as they are, items without their "1. " ordering prefix. */
    public static String displayTitle(ShoppingListItem item) {
        String title = item.getItemTitle();
        return isSeparator(item) ? title : title.replaceAll("^\\d{1,3}\\. ", "");
    }

    private void applyFilter() {
        shownItems.clear();
        for (ShoppingListItem item : allItems) {
            if (!isFiltering()) {
                shownItems.add(item);
            } else if (!isSeparator(item)
                    && displayTitle(item).toLowerCase(Locale.getDefault()).contains(filter)) {
                shownItems.add(item);
            }
        }
    }

    @Override
    public void notifyDataSetChanged() {
        applyFilter();
        super.notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return shownItems.size();
    }

    @Override
    public ShoppingListItem getItem(int position) {
        return shownItems.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ShoppingListItem item = getItem(position);
        LayoutInflater mInflater = (LayoutInflater) context
                .getSystemService(Activity.LAYOUT_INFLATER_SERVICE);
        if (item.isChecked() && hideChecked) {
            return mInflater.inflate(R.layout.list_row_hidden, parent, false);
        }
        View viewToUse = mInflater.inflate(R.layout.list_row, parent, false);
        ViewHolder holder = new ViewHolder();
        holder.titleText = (TextView) viewToUse.findViewById(R.id.row_item_title);
        holder.countText = (TextView) viewToUse.findViewById(R.id.row_item_count);
        holder.checkLine = viewToUse.findViewById(R.id.row_item_check);
        viewToUse.setTag(holder);
        holder.countText.setText(item.getItemCount() == 1 ? "" : String.valueOf(item.getItemCount()));
        if (item.isChecked()) {
            holder.checkLine.setVisibility(View.VISIBLE);
        }
        if (isSeparator(item)) {
            holder.titleText.setTypeface(null, Typeface.BOLD);
        }
        holder.titleText.setText(displayTitle(item));
        return viewToUse;
    }
}
