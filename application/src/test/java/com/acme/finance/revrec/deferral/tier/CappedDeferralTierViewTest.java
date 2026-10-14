package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedDeferralTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("code-580", "label-455");
        CappedDeferralTierView view = CappedDeferralTierViews.toCappedDeferralTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedDeferralTierViews.toCappedDeferralTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
