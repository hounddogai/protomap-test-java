package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualPolicyBreachRecordRequiredNameRule rule = new ManualPolicyBreachRecordRequiredNameRule("manual policy breach record needs this field");
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
