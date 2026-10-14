package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("code-480", "title-814");
        SpendLimitOverrideView view = SpendLimitOverrideViews.toSpendLimitOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitOverrideViews.toSpendLimitOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
