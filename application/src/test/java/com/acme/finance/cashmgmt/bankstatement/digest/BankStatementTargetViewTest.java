package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("code-286", "name-318");
        BankStatementTargetView view = BankStatementTargetViews.toBankStatementTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementTargetViews.toBankStatementTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
