package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalTier item = RenewalTiers.newRenewalTier("code-490", "label-632");
        RenewalTierView view = RenewalTierViews.toRenewalTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalTierViews.toRenewalTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
