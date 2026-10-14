package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingSummaryCodeLengthRule rule = new FilingSummaryCodeLengthRule(3600);
        FilingSummary item = FilingSummaries.newFilingSummary("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
