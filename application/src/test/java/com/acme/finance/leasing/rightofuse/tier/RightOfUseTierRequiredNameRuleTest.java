package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RightOfUseTierRequiredNameRule rule = new RightOfUseTierRequiredNameRule("right of use tier needs an entry");
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
