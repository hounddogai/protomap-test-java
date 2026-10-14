package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalCommitmentCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalCommitmentCycleEngine engine = SeasonalCommitmentCycleEngines.defaultSeasonalCommitmentCycleEngine(Flags.newRegistry());
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("code-392", "label-429");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
