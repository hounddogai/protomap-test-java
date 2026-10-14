package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceTierEngine engine = StandalonePriceTierEngines.defaultStandalonePriceTierEngine();
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("code-787", "name-42");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
