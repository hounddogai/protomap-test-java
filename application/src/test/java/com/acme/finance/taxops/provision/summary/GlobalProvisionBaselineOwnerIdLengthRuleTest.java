package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalProvisionBaselineOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        GlobalProvisionBaselineOwnerIdLengthRule rule = new GlobalProvisionBaselineOwnerIdLengthRule(1000);
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
