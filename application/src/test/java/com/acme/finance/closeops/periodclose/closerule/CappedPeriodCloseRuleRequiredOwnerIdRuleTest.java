package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseRuleRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        CappedPeriodCloseRuleRequiredOwnerIdRule rule = new CappedPeriodCloseRuleRequiredOwnerIdRule("capped period close rule needs an entry");
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
