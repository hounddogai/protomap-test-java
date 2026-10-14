package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachTierRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LimitBreachTierRequiredChecksumRule rule = new LimitBreachTierRequiredChecksumRule("limit breach tier needs a value");
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
