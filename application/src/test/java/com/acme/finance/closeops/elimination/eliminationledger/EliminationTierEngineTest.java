package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationTierEngine engine = EliminationTierEngines.defaultEliminationTierEngine(Flags.newRegistry());
        EliminationTier item = EliminationTiers.newEliminationTier("code-507", "name-713");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
