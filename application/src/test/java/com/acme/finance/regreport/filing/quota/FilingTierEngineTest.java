package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingTierEngine engine = FilingTierEngines.defaultFilingTierEngine(Flags.newRegistry());
        FilingTier item = FilingTiers.newFilingTier("code-74", "name-346");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
