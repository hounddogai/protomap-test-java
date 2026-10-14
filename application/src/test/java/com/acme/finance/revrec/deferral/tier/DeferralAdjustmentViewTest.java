package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("code-104", "title-505");
        DeferralAdjustmentView view = DeferralAdjustmentViews.toDeferralAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralAdjustmentViews.toDeferralAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
