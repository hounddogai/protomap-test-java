package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingBaseline item = FilingBaselines.newFilingBaseline("code-216", "title-729");
        FilingBaselineView view = FilingBaselineViews.toFilingBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingBaselineViews.toFilingBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
