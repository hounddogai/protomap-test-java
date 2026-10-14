package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedCommitmentMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedCommitmentMappingEngine engine = CappedCommitmentMappingEngines.defaultCappedCommitmentMappingEngine(Flags.newRegistry());
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("code-507", "name-100");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
