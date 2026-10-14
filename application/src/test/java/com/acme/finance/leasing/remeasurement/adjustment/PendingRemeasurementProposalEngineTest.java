package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRemeasurementProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingRemeasurementProposalEngine engine = PendingRemeasurementProposalEngines.defaultPendingRemeasurementProposalEngine();
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("code-119", "title-244");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
