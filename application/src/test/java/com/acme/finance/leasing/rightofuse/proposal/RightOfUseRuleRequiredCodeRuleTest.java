package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseRuleRequiredCodeRule rule = new RightOfUseRuleRequiredCodeRule("right of use rule needs a value");
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
