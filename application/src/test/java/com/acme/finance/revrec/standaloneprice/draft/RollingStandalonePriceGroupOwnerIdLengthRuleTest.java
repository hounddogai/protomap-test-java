package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceGroupOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        RollingStandalonePriceGroupOwnerIdLengthRule rule = new RollingStandalonePriceGroupOwnerIdLengthRule(255);
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("x", "y");
        item.setOwnerId("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
