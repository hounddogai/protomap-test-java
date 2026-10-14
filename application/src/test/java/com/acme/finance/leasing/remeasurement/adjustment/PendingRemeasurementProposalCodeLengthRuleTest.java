package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRemeasurementProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingRemeasurementProposalCodeLengthRule rule = new PendingRemeasurementProposalCodeLengthRule(64);
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
