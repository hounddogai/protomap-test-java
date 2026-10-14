package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantBundleEngine engine = CovenantBundleEngines.defaultCovenantBundleEngine(Flags.newRegistry());
        CovenantBundle item = CovenantBundles.newCovenantBundle("code-879", "name-498");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
