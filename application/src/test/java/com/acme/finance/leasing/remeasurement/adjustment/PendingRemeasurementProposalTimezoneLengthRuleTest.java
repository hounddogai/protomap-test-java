package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRemeasurementProposalTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        PendingRemeasurementProposalTimezoneLengthRule rule = new PendingRemeasurementProposalTimezoneLengthRule(120);
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("x", "y");
        item.setTimezone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
