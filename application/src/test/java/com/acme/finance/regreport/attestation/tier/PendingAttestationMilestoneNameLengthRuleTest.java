package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAttestationMilestoneNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingAttestationMilestoneNameLengthRule rule = new PendingAttestationMilestoneNameLengthRule(255);
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
