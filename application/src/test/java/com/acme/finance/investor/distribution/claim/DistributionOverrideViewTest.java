package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionOverride item = DistributionOverrides.newDistributionOverride("code-981", "name-817");
        DistributionOverrideView view = DistributionOverrideViews.toDistributionOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionOverrideViews.toDistributionOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
