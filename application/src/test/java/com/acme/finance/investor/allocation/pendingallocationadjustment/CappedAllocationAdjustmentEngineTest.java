package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedAllocationAdjustmentEngine engine = CappedAllocationAdjustmentEngines.defaultCappedAllocationAdjustmentEngine(Flags.newRegistry());
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("code-733", "label-322");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
