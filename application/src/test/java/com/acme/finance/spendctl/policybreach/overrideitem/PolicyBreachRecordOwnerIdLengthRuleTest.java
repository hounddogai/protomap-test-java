package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachRecordOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PolicyBreachRecordOwnerIdLengthRule rule = new PolicyBreachRecordOwnerIdLengthRule(32);
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("x", "y");
        item.setOwnerId("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
