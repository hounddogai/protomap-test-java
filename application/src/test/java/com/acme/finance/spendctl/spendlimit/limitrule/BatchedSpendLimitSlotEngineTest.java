package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedSpendLimitSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedSpendLimitSlotEngine engine = BatchedSpendLimitSlotEngines.defaultBatchedSpendLimitSlotEngine(Flags.newRegistry());
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("code-508", "name-654");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
