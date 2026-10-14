package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachRecordCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PolicyBreachRecordCeilingRangeRule rule = new PolicyBreachRecordCeilingRangeRule(3.3, 2679.2);
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("x", "y");
        item.setCeiling(2680.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
