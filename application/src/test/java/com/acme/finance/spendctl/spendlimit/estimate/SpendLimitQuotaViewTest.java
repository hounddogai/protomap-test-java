package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("code-520", "name-213");
        SpendLimitQuotaView view = SpendLimitQuotaViews.toSpendLimitQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitQuotaViews.toSpendLimitQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
