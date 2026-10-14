package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachRecordGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ManualPolicyBreachRecordGlAccountLengthRule rule = new ManualPolicyBreachRecordGlAccountLengthRule(3600);
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("x", "y");
        item.setGlAccount("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
