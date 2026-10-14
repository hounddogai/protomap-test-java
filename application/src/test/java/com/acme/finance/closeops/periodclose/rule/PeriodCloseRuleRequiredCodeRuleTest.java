package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseRuleRequiredCodeRule rule = new PeriodCloseRuleRequiredCodeRule("period close rule needs a value");
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
