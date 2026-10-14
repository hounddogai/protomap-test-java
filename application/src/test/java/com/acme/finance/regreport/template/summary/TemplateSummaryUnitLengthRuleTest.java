package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSummaryUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        TemplateSummaryUnitLengthRule rule = new TemplateSummaryUnitLengthRule(16);
        TemplateSummary item = TemplateSummaries.newTemplateSummary("x", "y");
        item.setUnit("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
