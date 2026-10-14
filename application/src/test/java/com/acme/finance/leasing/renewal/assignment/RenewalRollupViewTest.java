package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalRollup item = RenewalRollups.newRenewalRollup("code-428", "name-916");
        RenewalRollupView view = RenewalRollupViews.toRenewalRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalRollupViews.toRenewalRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
