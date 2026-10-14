package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDriverOverrideMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PrimaryDriverOverrideMaximumRangeRule rule = new PrimaryDriverOverrideMaximumRangeRule(5.4, 3771.4);
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("x", "y");
        item.setMaximum(3772.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
