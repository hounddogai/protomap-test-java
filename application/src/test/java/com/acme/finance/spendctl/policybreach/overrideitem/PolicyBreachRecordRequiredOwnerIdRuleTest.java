package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachRecordRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PolicyBreachRecordRequiredOwnerIdRule rule = new PolicyBreachRecordRequiredOwnerIdRule("policy breach record needs an entry");
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
