package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseTemplateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PeriodCloseTemplateRequiredNameRule rule = new PeriodCloseTemplateRequiredNameRule("period close template needs an entry");
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
