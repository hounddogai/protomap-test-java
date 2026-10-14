package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientFilingWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("code-142", "title-217");
        LenientFilingWindowView view = LenientFilingWindowViews.toLenientFilingWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientFilingWindowViews.toLenientFilingWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
