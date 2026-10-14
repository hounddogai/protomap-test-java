package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("code-482", "label-841");
        GlobalSpendLimitOverrideView view = GlobalSpendLimitOverrideViews.toGlobalSpendLimitOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalSpendLimitOverrideViews.toGlobalSpendLimitOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
