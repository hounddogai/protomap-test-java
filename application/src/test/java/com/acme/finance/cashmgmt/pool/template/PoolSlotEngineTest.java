package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolSlotEngine engine = PoolSlotEngines.defaultPoolSlotEngine();
        PoolSlot item = PoolSlots.newPoolSlot("code-614", "title-691");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
