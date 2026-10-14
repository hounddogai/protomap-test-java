package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredDriverWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredDriverWindowEngine engine = TieredDriverWindowEngines.defaultTieredDriverWindowEngine(Flags.newRegistry());
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("code-810", "name-157");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
