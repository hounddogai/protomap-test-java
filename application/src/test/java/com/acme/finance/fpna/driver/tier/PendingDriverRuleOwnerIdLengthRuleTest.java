package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverRuleOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PendingDriverRuleOwnerIdLengthRule rule = new PendingDriverRuleOwnerIdLengthRule(1000);
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
