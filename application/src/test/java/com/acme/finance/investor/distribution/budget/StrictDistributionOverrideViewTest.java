package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictDistributionOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictDistributionOverride item = StrictDistributionOverrides.newStrictDistributionOverride("code-37", "label-262");
        StrictDistributionOverrideView view = StrictDistributionOverrideViews.toStrictDistributionOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictDistributionOverrideViews.toStrictDistributionOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
