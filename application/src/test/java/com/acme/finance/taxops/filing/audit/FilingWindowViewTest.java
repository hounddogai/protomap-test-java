package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingWindow item = FilingWindows.newFilingWindow("code-405", "label-24");
        FilingWindowView view = FilingWindowViews.toFilingWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingWindowViews.toFilingWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
