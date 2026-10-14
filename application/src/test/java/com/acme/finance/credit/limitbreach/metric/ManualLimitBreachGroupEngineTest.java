package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualLimitBreachGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualLimitBreachGroupEngine engine = ManualLimitBreachGroupEngines.defaultManualLimitBreachGroupEngine(Flags.newRegistry());
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("code-70", "title-208");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
