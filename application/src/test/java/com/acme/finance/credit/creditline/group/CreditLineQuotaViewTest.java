package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("code-297", "title-790");
        CreditLineQuotaView view = CreditLineQuotaViews.toCreditLineQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineQuotaViews.toCreditLineQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
