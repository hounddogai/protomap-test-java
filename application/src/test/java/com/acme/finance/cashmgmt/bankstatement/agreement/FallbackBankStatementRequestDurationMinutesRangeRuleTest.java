package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FallbackBankStatementRequestDurationMinutesRangeRule rule = new FallbackBankStatementRequestDurationMinutesRangeRule(80, 120);
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
