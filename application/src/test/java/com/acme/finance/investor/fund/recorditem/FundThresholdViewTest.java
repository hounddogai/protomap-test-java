package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundThreshold item = FundThresholds.newFundThreshold("code-456", "title-638");
        FundThresholdView view = FundThresholdViews.toFundThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundThresholdViews.toFundThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
