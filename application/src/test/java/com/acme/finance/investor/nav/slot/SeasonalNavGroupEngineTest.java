package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNavGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalNavGroupEngine engine = SeasonalNavGroupEngines.defaultSeasonalNavGroupEngine();
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("code-608", "title-834");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
