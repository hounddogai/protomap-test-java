package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementQuotaCodeLengthRule rule = new BankStatementQuotaCodeLengthRule(80);
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
