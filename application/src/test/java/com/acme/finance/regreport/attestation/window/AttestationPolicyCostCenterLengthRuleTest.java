package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationPolicyCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        AttestationPolicyCostCenterLengthRule rule = new AttestationPolicyCostCenterLengthRule(80);
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("x", "y");
        item.setCostCenter("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
