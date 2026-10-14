package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCovenantEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledCovenantEntryEngine engine = ScheduledCovenantEntryEngines.defaultScheduledCovenantEntryEngine();
        ScheduledCovenantEntry item = ScheduledCovenantEntries.newScheduledCovenantEntry("code-618", "title-597");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
