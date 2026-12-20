# ShoppingList
<p align="center">
Keep your shoppinglist synchronized with others in your household.<br><br>


<img src=screenshots/1.png width=250 />
<img src=screenshots/2.png width=250 /><br><br>
Add favorites and add quick add them to your list.<br><br>
<img src=screenshots/3.png width=250 />
<img src=screenshots/4.png width=250 /><br><br>
</p>

###Installation
Go to Settings  
Host: `example.org/sholi/api.php`  
Authentication : Enter the API key defined during the backend installation.

Scanning QR codes or barcodes (quick setup, adding items) needs the ZXing app "Barcode Scanner":
[BarcodeScanner-4.7.8.apk](https://github.com/zxing/zxing/releases/download/BS-4.7.8/BarcodeScanner-4.7.8.apk)

### Changelog

#### Version 1.6 (Matthias Goebl)
- Added search field to filter the list (headlines are hidden while searching, clear button and back key reset the search)
- Updated to Android SDK 37 (requires Android 5.0 or newer)

#### Version 1.5 (Matthias Goebl)
- Hide numbers used for ordering list entries ("1. ", "2. ",..), but not for headings
- Interpret list entries containing "\*\*\*" as headlines and show them in bold face and prevent unticking
- Added option to rename and delete a selected item
- Added option to add item by scanning a qr code (needs backend support)
- Option to hide checked items
- Menu access to cached list, save checkmarks in cached list
- Added option to scan QR code using the front camera (for a wall mounted tablet)
- Added save and update of checked attribute

#### Version 1.4
- Quick setup with QR Code (App "Barcode Scanner" required, also available in FDroid)
- Added categories for items
- Added possibility to check for backend updates
- Added translation for predictions

#### Version 1.3
- Added predictions
- Removed unused library
- Backend compatibility check
- Host url does not have to end with / or api.php anymore
- When no item is selected, question if list should be cleared

#### Version 1.2
*Not released (version number skipped)*

#### Version 1.1
**WORKS ONLY WITH NEW BACKEND!**
- Multiple bugfixes
- Improved error handling
- Add favorites from current list
- Add multiple items from favorites
- Select and then remove multiple items
- New icon (Thanks beli3ver!)

###Feedback
Please do never hesitate to open an issue!<br>

