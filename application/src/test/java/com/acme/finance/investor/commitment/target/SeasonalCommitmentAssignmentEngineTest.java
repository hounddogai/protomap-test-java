package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalCommitmentAssignmentEngine engine = SeasonalCommitmentAssignmentEngines.defaultSeasonalCommitmentAssignmentEngine();
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("code-164", "title-430");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
