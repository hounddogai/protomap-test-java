package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("code-971", "label-467");
        BankStatementRollupView view = BankStatementRollupViews.toBankStatementRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementRollupViews.toBankStatementRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
