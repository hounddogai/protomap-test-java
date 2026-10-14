package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachManifestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PolicyBreachManifestLabelLengthRule rule = new PolicyBreachManifestLabelLengthRule(255);
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
