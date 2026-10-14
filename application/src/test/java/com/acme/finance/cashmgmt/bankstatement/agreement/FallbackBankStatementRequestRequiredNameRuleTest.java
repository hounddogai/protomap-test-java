package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackBankStatementRequestRequiredNameRule rule = new FallbackBankStatementRequestRequiredNameRule("fallback bank statement request needs this field");
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
