package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAdjustmentFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        TemplateAdjustmentFiscalPeriodLengthRule rule = new TemplateAdjustmentFiscalPeriodLengthRule(1000);
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("x", "y");
        item.setFiscalPeriod("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
