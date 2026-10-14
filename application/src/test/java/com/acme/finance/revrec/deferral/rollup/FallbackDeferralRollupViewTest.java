package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackDeferralRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("code-577", "title-565");
        FallbackDeferralRollupView view = FallbackDeferralRollupViews.toFallbackDeferralRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackDeferralRollupViews.toFallbackDeferralRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
