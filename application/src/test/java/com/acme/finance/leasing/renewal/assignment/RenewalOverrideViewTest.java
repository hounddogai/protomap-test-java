package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalOverride item = RenewalOverrides.newRenewalOverride("code-40", "title-382");
        RenewalOverrideView view = RenewalOverrideViews.toRenewalOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalOverrideViews.toRenewalOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
