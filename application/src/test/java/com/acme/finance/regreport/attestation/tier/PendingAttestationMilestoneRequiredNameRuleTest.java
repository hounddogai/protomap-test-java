package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAttestationMilestoneRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingAttestationMilestoneRequiredNameRule rule = new PendingAttestationMilestoneRequiredNameRule("pending attestation milestone needs this field");
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
