package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        FallbackBankStatementRequestCurrencyLengthRule rule = new FallbackBankStatementRequestCurrencyLengthRule(86400);
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("x", "y");
        item.setCurrency("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
