package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationExceptionLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ConsolidationExceptionLabelLengthRule rule = new ConsolidationExceptionLabelLengthRule(1000);
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
