package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("code-56", "label-930");
        BankStatementEstimateView view = BankStatementEstimateViews.toBankStatementEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementEstimateViews.toBankStatementEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
