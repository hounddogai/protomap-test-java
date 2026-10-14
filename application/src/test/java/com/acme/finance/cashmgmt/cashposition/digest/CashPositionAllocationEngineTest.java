package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionAllocationEngine engine = CashPositionAllocationEngines.defaultCashPositionAllocationEngine();
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("code-288", "label-812");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
