package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantOverrideRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        CovenantOverrideRetriesRangeRule rule = new CovenantOverrideRetriesRangeRule(120, 86400);
        CovenantOverride item = CovenantOverrides.newCovenantOverride("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
