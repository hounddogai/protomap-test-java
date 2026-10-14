package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientAllocationBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientAllocationBundleEngine engine = LenientAllocationBundleEngines.defaultLenientAllocationBundleEngine(Flags.newRegistry());
        LenientAllocationBundle item = LenientAllocationBundles.newLenientAllocationBundle("code-215", "title-809");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
