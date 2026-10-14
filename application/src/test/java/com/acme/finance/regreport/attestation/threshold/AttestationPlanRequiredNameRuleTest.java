package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationPlanRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AttestationPlanRequiredNameRule rule = new AttestationPlanRequiredNameRule("attestation plan needs an entry");
        AttestationPlan item = AttestationPlans.newAttestationPlan("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
