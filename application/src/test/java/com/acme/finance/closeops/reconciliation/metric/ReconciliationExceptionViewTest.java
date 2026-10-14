package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("code-308", "label-89");
        ReconciliationExceptionView view = ReconciliationExceptionViews.toReconciliationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationExceptionViews.toReconciliationExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
