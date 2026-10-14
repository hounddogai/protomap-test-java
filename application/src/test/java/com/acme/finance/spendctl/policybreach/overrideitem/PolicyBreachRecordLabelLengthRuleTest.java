package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachRecordLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PolicyBreachRecordLabelLengthRule rule = new PolicyBreachRecordLabelLengthRule(120);
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
