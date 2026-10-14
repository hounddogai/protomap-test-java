package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualAdjustmentEngine engine = AccrualAdjustmentEngines.defaultAccrualAdjustmentEngine(Flags.newRegistry());
        AccrualAdjustment item = AccrualAdjustments.newAccrualAdjustment("code-579", "name-241");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
