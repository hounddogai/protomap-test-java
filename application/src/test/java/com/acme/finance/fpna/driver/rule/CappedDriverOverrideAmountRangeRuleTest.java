package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDriverOverrideAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CappedDriverOverrideAmountRangeRule rule = new CappedDriverOverrideAmountRangeRule(8.2, 1507.5);
        CappedDriverOverride item = CappedDriverOverrides.newCappedDriverOverride("x", "y");
        item.setAmount(1509.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
