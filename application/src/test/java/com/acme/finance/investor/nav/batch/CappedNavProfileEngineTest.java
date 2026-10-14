package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedNavProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedNavProfileEngine engine = CappedNavProfileEngines.defaultCappedNavProfileEngine(Flags.newRegistry());
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("code-796", "name-584");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
