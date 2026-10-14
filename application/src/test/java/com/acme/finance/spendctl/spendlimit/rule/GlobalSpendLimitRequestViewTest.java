package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("code-834", "name-519");
        GlobalSpendLimitRequestView view = GlobalSpendLimitRequestViews.toGlobalSpendLimitRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalSpendLimitRequestViews.toGlobalSpendLimitRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
