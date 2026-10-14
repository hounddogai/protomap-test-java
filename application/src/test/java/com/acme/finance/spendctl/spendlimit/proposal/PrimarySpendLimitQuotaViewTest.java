package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("code-437", "name-273");
        PrimarySpendLimitQuotaView view = PrimarySpendLimitQuotaViews.toPrimarySpendLimitQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimarySpendLimitQuotaViews.toPrimarySpendLimitQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
