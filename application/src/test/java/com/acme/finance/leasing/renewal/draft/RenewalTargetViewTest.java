package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalTarget item = RenewalTargets.newRenewalTarget("code-446", "title-795");
        RenewalTargetView view = RenewalTargetViews.toRenewalTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalTargetViews.toRenewalTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
