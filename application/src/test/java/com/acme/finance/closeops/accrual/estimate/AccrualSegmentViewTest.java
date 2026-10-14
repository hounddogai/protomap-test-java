package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualSegment item = AccrualSegments.newAccrualSegment("code-964", "name-55");
        AccrualSegmentView view = AccrualSegmentViews.toAccrualSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualSegmentViews.toAccrualSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
