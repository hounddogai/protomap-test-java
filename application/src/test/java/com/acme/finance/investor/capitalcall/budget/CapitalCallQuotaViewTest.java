package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("code-297", "label-117");
        CapitalCallQuotaView view = CapitalCallQuotaViews.toCapitalCallQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallQuotaViews.toCapitalCallQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
