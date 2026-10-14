package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnProfileEngine engine = StatutoryReturnProfileEngines.defaultStatutoryReturnProfileEngine();
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("code-917", "name-204");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
