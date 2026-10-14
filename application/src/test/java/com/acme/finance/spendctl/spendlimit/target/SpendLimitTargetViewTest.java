package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("code-704", "label-151");
        SpendLimitTargetView view = SpendLimitTargetViews.toSpendLimitTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitTargetViews.toSpendLimitTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
