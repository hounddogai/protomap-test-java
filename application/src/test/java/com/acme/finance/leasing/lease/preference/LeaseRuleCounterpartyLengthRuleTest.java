package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseRuleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        LeaseRuleCounterpartyLengthRule rule = new LeaseRuleCounterpartyLengthRule(3600);
        LeaseRule item = LeaseRules.newLeaseRule("x", "y");
        item.setCounterparty("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
