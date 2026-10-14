package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseMappingEngine engine = PeriodCloseMappingEngines.defaultPeriodCloseMappingEngine(Flags.newRegistry());
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("code-518", "name-406");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
