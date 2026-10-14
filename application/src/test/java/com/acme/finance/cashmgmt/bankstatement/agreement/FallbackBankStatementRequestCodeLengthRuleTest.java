package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackBankStatementRequestCodeLengthRule rule = new FallbackBankStatementRequestCodeLengthRule(1000);
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
