package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("code-152", "title-866");
        PendingTaxLotSegmentView view = PendingTaxLotSegmentViews.toPendingTaxLotSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingTaxLotSegmentViews.toPendingTaxLotSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
