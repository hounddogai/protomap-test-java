package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualCollateralSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("code-403", "title-95");
        ManualCollateralSegmentView view = ManualCollateralSegmentViews.toManualCollateralSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualCollateralSegmentViews.toManualCollateralSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
