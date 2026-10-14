package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("code-288", "name-217");
        WithholdingQuotaView view = WithholdingQuotaViews.toWithholdingQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingQuotaViews.toWithholdingQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
