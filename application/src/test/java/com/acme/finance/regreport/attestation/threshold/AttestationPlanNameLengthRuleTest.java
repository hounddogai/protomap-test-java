package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationPlanNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AttestationPlanNameLengthRule rule = new AttestationPlanNameLengthRule(120);
        AttestationPlan item = AttestationPlans.newAttestationPlan("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
