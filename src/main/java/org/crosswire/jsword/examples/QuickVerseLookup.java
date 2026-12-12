/**
 * Distribution License:
 * JSword is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License, version 2.1 or later
 * as published by the Free Software Foundation. This program is distributed
 * in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 * the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU Lesser General Public License for more details.
 *
 * The License is available on the internet at:
 *      http://www.gnu.org/copyleft/lgpl.html
 * or by writing to:
 *      Free Software Foundation, Inc.
 *      59 Temple Place - Suite 330
 *      Boston, MA 02111-1307, USA
 *
 * (c) CrossWire Bible Society, 2005 - 2026
 *
 */
package org.crosswire.jsword.examples;

import org.crosswire.jsword.book.Book;
import org.crosswire.jsword.book.BookData;
import org.crosswire.jsword.book.BookException;
import org.crosswire.jsword.book.Books;
import org.crosswire.jsword.book.OSISUtil;
import org.crosswire.jsword.passage.Key;
import org.crosswire.jsword.passage.NoSuchKeyException;

/**
 * A simple example that looks up one Bible verse and prints it.
 * It uses John 3:16 from the KJV unless you give it something else.
 */
public class QuickVerseLookup {

    /**
     * Looks up a verse and prints it.
     *
     * @param args      
*/
    public static void main(String[] args) {
        String reference = "John 3:16";
        String bibleName = "KJV";

        if (args.length > 0) {
            reference = args[0];
        }
        if (args.length > 1) {
            bibleName = args[1];
        }

        // Find the Bible on this computer. It is null if it isn't installed.
        Book book = Books.installed().getBook(bibleName);
        if (book == null) {
            System.out.println(bibleName + " is not installed. Install it and try again.");
            return;
        }

        try {
            // Turn the text into a Key, get that passage, then strip the XML
            Key key = book.getKey(reference);
            BookData data = new BookData(book, key);
            System.out.println(reference + ": " + OSISUtil.getCanonicalText(data.getOsisFragment()));
        } catch (NoSuchKeyException e) {
            System.out.println("Could not find " + reference);
        } catch (BookException e) {
            System.out.println("Problem reading " + bibleName + ": " + e.getMessage());
        }
    }
}