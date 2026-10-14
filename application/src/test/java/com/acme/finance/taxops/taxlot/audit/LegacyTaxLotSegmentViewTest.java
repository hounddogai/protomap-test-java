package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyTaxLotSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyTaxLotSegment item = LegacyTaxLotSegments.newLegacyTaxLotSegment("code-803", "title-939");
        LegacyTaxLotSegmentView view = LegacyTaxLotSegmentViews.toLegacyTaxLotSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyTaxLotSegmentViews.toLegacyTaxLotSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
