package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("code-701", "name-992");
        AccrualBaselineView view = AccrualBaselineViews.toAccrualBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualBaselineViews.toAccrualBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
