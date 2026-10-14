package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachManifestOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PolicyBreachManifestOwnerIdLengthRule rule = new PolicyBreachManifestOwnerIdLengthRule(86400);
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
