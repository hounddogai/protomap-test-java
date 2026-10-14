package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTierLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        RightOfUseTierLocaleLengthRule rule = new RightOfUseTierLocaleLengthRule(1000);
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("x", "y");
        item.setLocale("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
