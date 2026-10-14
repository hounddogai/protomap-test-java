package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedPeriodCloseRuleRequiredCodeRule rule = new CappedPeriodCloseRuleRequiredCodeRule("capped period close rule needs a value");
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
