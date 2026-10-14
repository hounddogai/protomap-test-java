package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryDeferralTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("code-111", "label-145");
        PrimaryDeferralTierView view = PrimaryDeferralTierViews.toPrimaryDeferralTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryDeferralTierViews.toPrimaryDeferralTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
