package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        FallbackPolicyBreachRecordVersionRangeRule rule = new FallbackPolicyBreachRecordVersionRangeRule(255, 3600);
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
