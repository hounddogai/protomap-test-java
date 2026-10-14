package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateSummaryCodeLengthRule rule = new TemplateSummaryCodeLengthRule(3600);
        TemplateSummary item = TemplateSummaries.newTemplateSummary("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
