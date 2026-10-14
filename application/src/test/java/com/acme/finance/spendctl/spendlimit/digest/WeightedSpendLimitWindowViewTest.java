package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedSpendLimitWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("code-535", "label-700");
        WeightedSpendLimitWindowView view = WeightedSpendLimitWindowViews.toWeightedSpendLimitWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedSpendLimitWindowViews.toWeightedSpendLimitWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
