package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseTierLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        PrimaryRightOfUseTierLocaleLengthRule rule = new PrimaryRightOfUseTierLocaleLengthRule(16);
        PrimaryRightOfUseTier item = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier("x", "y");
        item.setLocale("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
