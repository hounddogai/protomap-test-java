package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("code-749", "name-309");
        FallbackDeferralOverrideView view = FallbackDeferralOverrideViews.toFallbackDeferralOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackDeferralOverrideViews.toFallbackDeferralOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
