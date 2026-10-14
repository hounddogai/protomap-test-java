package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PeriodCloseRuleRequiredNameRule rule = new PeriodCloseRuleRequiredNameRule("period close rule needs a value");
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
