package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BankStatementVarianceRequiredCodeRule rule = new BankStatementVarianceRequiredCodeRule("bank statement variance needs this field");
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
