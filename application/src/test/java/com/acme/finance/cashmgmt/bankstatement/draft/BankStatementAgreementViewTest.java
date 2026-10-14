package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("code-105", "name-151");
        BankStatementAgreementView view = BankStatementAgreementViews.toBankStatementAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementAgreementViews.toBankStatementAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
