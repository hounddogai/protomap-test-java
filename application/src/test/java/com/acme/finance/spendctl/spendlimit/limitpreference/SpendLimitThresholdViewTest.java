package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("code-643", "label-467");
        SpendLimitThresholdView view = SpendLimitThresholdViews.toSpendLimitThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitThresholdViews.toSpendLimitThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
