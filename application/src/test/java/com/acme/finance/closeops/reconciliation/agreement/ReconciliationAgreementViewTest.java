package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationAgreement item = ReconciliationAgreements.newReconciliationAgreement("code-655", "name-326");
        ReconciliationAgreementView view = ReconciliationAgreementViews.toReconciliationAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationAgreementViews.toReconciliationAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
