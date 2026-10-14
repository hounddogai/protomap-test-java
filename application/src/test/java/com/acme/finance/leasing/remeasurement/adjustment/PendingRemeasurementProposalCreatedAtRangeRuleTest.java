package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRemeasurementProposalCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PendingRemeasurementProposalCreatedAtRangeRule rule = new PendingRemeasurementProposalCreatedAtRangeRule(16, 3600);
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
