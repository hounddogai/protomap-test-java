package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("code-416", "label-93");
        ReconciliationVarianceView view = ReconciliationVarianceViews.toReconciliationVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationVarianceViews.toReconciliationVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
