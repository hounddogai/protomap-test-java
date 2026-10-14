package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("code-34", "title-548");
        SpendLimitRequestView view = SpendLimitRequestViews.toSpendLimitRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitRequestViews.toSpendLimitRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
