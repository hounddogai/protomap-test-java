package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("code-552", "title-762");
        CashPositionSegmentView view = CashPositionSegmentViews.toCashPositionSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionSegmentViews.toCashPositionSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
