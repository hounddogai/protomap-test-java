package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        FallbackPolicyBreachRecordUnitLengthRule rule = new FallbackPolicyBreachRecordUnitLengthRule(120);
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
