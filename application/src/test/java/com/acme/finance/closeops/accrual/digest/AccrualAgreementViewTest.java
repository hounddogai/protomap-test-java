package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("code-340", "name-119");
        AccrualAgreementView view = AccrualAgreementViews.toAccrualAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualAgreementViews.toAccrualAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
