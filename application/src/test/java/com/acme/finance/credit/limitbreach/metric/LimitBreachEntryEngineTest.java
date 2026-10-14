package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachEntryEngine engine = LimitBreachEntryEngines.defaultLimitBreachEntryEngine(Flags.newRegistry());
        LimitBreachEntry item = LimitBreachEntries.newLimitBreachEntry("code-123", "name-879");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
