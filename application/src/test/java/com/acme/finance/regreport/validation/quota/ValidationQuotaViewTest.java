package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationQuota item = ValidationQuotas.newValidationQuota("code-504", "name-700");
        ValidationQuotaView view = ValidationQuotaViews.toValidationQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationQuotaViews.toValidationQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
