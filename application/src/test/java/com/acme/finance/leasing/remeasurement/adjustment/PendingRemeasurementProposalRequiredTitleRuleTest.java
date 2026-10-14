package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRemeasurementProposalRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingRemeasurementProposalRequiredTitleRule rule = new PendingRemeasurementProposalRequiredTitleRule("pending remeasurement proposal needs an entry");
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
