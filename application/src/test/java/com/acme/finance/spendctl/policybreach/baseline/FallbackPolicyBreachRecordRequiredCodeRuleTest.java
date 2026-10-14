package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackPolicyBreachRecordRequiredCodeRule rule = new FallbackPolicyBreachRecordRequiredCodeRule("fallback policy breach record needs an entry");
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
