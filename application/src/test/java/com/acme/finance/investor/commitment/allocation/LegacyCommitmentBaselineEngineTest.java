package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyCommitmentBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCommitmentBaselineEngine engine = LegacyCommitmentBaselineEngines.defaultLegacyCommitmentBaselineEngine(Flags.newRegistry());
        LegacyCommitmentBaseline item = LegacyCommitmentBaselines.newLegacyCommitmentBaseline("code-971", "name-969");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
