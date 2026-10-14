package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("code-828", "name-621");
        BankStatementPolicyView view = BankStatementPolicyViews.toBankStatementPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementPolicyViews.toBankStatementPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
