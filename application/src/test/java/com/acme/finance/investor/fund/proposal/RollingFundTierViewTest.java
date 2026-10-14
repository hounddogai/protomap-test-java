package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingFundTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingFundTier item = RollingFundTiers.newRollingFundTier("code-993", "title-113");
        RollingFundTierView view = RollingFundTierViews.toRollingFundTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingFundTierViews.toRollingFundTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
