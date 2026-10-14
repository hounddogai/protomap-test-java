package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("code-302", "name-795");
        PendingBankStatementEstimateView view = PendingBankStatementEstimateViews.toPendingBankStatementEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingBankStatementEstimateViews.toPendingBankStatementEstimateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
