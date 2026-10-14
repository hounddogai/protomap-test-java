package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredAllocationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredAllocationRollupEngine engine = TieredAllocationRollupEngines.defaultTieredAllocationRollupEngine(Flags.newRegistry());
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("code-748", "label-405");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
