package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAttestationMilestoneRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PendingAttestationMilestoneRatioRangeRule rule = new PendingAttestationMilestoneRatioRangeRule(4.7, 1222.7);
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("x", "y");
        item.setRatio(1224.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
