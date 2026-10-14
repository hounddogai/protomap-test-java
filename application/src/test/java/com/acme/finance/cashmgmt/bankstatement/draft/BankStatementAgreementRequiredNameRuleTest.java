package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BankStatementAgreementRequiredNameRule rule = new BankStatementAgreementRequiredNameRule("bank statement agreement needs an entry");
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
