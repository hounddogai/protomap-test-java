package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("code-702", "name-716");
        BankStatementOverrideView view = BankStatementOverrideViews.toBankStatementOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementOverrideViews.toBankStatementOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
