package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachEntryLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        PolicyBreachEntryLocaleLengthRule rule = new PolicyBreachEntryLocaleLengthRule(16);
        PolicyBreachEntry item = PolicyBreachEntries.newPolicyBreachEntry("x", "y");
        item.setLocale("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
