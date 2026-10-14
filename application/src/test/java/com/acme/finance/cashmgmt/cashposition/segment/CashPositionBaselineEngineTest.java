package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionBaselineEngine engine = CashPositionBaselineEngines.defaultCashPositionBaselineEngine(Flags.newRegistry());
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("code-912", "name-954");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
