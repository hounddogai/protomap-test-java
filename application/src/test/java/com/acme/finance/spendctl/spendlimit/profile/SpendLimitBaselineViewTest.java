package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitBaseline item = SpendLimitBaselines.newSpendLimitBaseline("code-653", "name-392");
        SpendLimitBaselineView view = SpendLimitBaselineViews.toSpendLimitBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitBaselineViews.toSpendLimitBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
