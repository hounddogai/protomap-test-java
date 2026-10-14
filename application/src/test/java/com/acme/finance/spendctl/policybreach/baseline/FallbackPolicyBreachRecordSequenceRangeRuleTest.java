package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        FallbackPolicyBreachRecordSequenceRangeRule rule = new FallbackPolicyBreachRecordSequenceRangeRule(32, 80);
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("x", "y");
        item.setSequence(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
