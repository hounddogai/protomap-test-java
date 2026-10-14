package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralOverride item = DeferralOverrides.newDeferralOverride("code-743", "label-202");
        DeferralOverrideView view = DeferralOverrideViews.toDeferralOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralOverrideViews.toDeferralOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
