package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackBankStatementRequestRequiredCodeRule rule = new FallbackBankStatementRequestRequiredCodeRule("fallback bank statement request needs a value");
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
