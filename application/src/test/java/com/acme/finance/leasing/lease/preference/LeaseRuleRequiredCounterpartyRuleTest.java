package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseRuleRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        LeaseRuleRequiredCounterpartyRule rule = new LeaseRuleRequiredCounterpartyRule("lease rule needs an entry");
        LeaseRule item = LeaseRules.newLeaseRule("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
