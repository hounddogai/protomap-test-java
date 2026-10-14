package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionRecordEngine engine = CashPositionRecordEngines.defaultCashPositionRecordEngine();
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("code-812", "name-527");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
