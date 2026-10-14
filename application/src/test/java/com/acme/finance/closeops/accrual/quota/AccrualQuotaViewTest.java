package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualQuota item = AccrualQuotas.newAccrualQuota("code-223", "label-671");
        AccrualQuotaView view = AccrualQuotaViews.toAccrualQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualQuotaViews.toAccrualQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
