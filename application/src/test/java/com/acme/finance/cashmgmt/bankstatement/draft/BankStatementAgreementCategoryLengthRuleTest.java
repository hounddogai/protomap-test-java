package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementAgreementCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        BankStatementAgreementCategoryLengthRule rule = new BankStatementAgreementCategoryLengthRule(3600);
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
