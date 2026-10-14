package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultLimitBreachQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("code-536", "title-708");
        DefaultLimitBreachQuotaView view = DefaultLimitBreachQuotaViews.toDefaultLimitBreachQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultLimitBreachQuotaViews.toDefaultLimitBreachQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
