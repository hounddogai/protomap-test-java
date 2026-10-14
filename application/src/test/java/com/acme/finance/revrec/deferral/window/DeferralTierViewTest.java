package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralTier item = DeferralTiers.newDeferralTier("code-346", "title-627");
        DeferralTierView view = DeferralTierViews.toDeferralTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralTierViews.toDeferralTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
