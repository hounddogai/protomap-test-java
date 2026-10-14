package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationScoreEngine engine = ConsolidationScoreEngines.defaultConsolidationScoreEngine(Flags.newRegistry());
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("code-522", "name-548");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
