package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingGroupEngine engine = FilingGroupEngines.defaultFilingGroupEngine();
        FilingGroup item = FilingGroups.newFilingGroup("code-210", "title-495");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
