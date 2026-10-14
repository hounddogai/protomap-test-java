package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedFilingBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("code-749", "name-645");
        CappedFilingBaselineView view = CappedFilingBaselineViews.toCappedFilingBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedFilingBaselineViews.toCappedFilingBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
