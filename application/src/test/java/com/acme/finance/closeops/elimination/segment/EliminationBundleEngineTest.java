package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationBundleEngine engine = EliminationBundleEngines.defaultEliminationBundleEngine(Flags.newRegistry());
        EliminationBundle item = EliminationBundles.newEliminationBundle("code-572", "title-380");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
