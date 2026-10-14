package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackBankStatementRequestRequiredLabelRule rule = new FallbackBankStatementRequestRequiredLabelRule("fallback bank statement request needs a value");
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
