package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("code-292", "label-82");
        BankStatementVarianceView view = BankStatementVarianceViews.toBankStatementVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementVarianceViews.toBankStatementVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
