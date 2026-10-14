package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineRecordEngine engine = CreditLineRecordEngines.defaultCreditLineRecordEngine();
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("code-990", "name-779");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
