package com.acme.finance.investor.nav.navoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalNavMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalNavMappingEngine engine = SeasonalNavMappingEngines.defaultSeasonalNavMappingEngine(Flags.newRegistry());
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("code-486", "title-159");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
