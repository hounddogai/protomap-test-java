package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundTier item = FundTiers.newFundTier("code-539", "title-919");
        FundTierView view = FundTierViews.toFundTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundTierViews.toFundTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
