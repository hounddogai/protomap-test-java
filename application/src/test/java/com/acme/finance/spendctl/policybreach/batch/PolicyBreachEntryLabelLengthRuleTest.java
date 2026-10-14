package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachEntryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PolicyBreachEntryLabelLengthRule rule = new PolicyBreachEntryLabelLengthRule(16);
        PolicyBreachEntry item = PolicyBreachEntries.newPolicyBreachEntry("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
