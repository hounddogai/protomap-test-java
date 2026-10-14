package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryCommitmentAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryCommitmentAssignmentEngine engine = PrimaryCommitmentAssignmentEngines.defaultPrimaryCommitmentAssignmentEngine(Flags.newRegistry());
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("code-267", "label-422");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
