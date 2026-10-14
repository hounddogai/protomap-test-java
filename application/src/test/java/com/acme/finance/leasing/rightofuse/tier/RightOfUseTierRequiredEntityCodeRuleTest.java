package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTierRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        RightOfUseTierRequiredEntityCodeRule rule = new RightOfUseTierRequiredEntityCodeRule("right of use tier needs an entry");
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
