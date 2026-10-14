package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("code-667", "name-472");
        WeightedRenewalOverrideView view = WeightedRenewalOverrideViews.toWeightedRenewalOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedRenewalOverrideViews.toWeightedRenewalOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
