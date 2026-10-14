package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTierRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        RightOfUseTierRequiredLocaleRule rule = new RightOfUseTierRequiredLocaleRule("right of use tier needs a value");
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
