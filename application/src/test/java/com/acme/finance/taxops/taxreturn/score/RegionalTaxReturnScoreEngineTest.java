package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalTaxReturnScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalTaxReturnScoreEngine engine = RegionalTaxReturnScoreEngines.defaultRegionalTaxReturnScoreEngine(Flags.newRegistry());
        RegionalTaxReturnScore item = RegionalTaxReturnScores.newRegionalTaxReturnScore("code-834", "name-54");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
