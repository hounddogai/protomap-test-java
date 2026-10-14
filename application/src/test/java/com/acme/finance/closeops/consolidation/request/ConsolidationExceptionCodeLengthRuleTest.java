package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ConsolidationExceptionCodeLengthRule rule = new ConsolidationExceptionCodeLengthRule(80);
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
