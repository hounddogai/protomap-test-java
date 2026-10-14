package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AttestationPlanCodeLengthRule rule = new AttestationPlanCodeLengthRule(80);
        AttestationPlan item = AttestationPlans.newAttestationPlan("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
