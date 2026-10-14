package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingBundle item = FilingBundles.newFilingBundle("code-80", "label-373");
        FilingBundleView view = FilingBundleViews.toFilingBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingBundleViews.toFilingBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
