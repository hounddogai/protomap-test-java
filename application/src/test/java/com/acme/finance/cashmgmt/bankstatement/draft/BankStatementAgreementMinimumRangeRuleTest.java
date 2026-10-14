package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementAgreementMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        BankStatementAgreementMinimumRangeRule rule = new BankStatementAgreementMinimumRangeRule(8.5, 527.9);
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("x", "y");
        item.setMinimum(529.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
