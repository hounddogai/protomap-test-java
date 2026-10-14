package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnSegment item = TaxReturnSegments.newTaxReturnSegment("code-859", "name-561");
        TaxReturnSegmentView view = TaxReturnSegmentViews.toTaxReturnSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnSegmentViews.toTaxReturnSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
