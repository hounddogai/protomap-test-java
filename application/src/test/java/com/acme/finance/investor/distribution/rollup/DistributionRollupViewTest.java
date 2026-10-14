package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionRollup item = DistributionRollups.newDistributionRollup("code-656", "label-740");
        DistributionRollupView view = DistributionRollupViews.toDistributionRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionRollupViews.toDistributionRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
