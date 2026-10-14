package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionAdjustmentEngine engine = CashPositionAdjustmentEngines.defaultCashPositionAdjustmentEngine(Flags.newRegistry());
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("code-248", "label-43");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
