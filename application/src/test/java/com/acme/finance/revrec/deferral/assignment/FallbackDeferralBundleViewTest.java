package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackDeferralBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("code-630", "title-708");
        FallbackDeferralBundleView view = FallbackDeferralBundleViews.toFallbackDeferralBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackDeferralBundleViews.toFallbackDeferralBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
