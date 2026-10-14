package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingQuota item = BillingQuotas.newBillingQuota("code-379", "title-198");
        BillingQuotaView view = BillingQuotaViews.toBillingQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingQuotaViews.toBillingQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
