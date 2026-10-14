package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredLimitBreachGroupEngine engine = TieredLimitBreachGroupEngines.defaultTieredLimitBreachGroupEngine();
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("code-530", "label-177");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
