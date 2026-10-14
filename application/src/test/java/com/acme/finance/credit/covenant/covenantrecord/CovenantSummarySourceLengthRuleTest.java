package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantSummarySourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        CovenantSummarySourceLengthRule rule = new CovenantSummarySourceLengthRule(64);
        CovenantSummary item = CovenantSummaries.newCovenantSummary("x", "y");
        item.setSource("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
