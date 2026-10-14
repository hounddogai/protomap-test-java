package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseRuleRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        RightOfUseRuleRequiredUnitRule rule = new RightOfUseRuleRequiredUnitRule("right of use rule needs this field");
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
