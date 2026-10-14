package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseTemplateRequiredCodeRule rule = new PeriodCloseTemplateRequiredCodeRule("period close template needs this field");
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
