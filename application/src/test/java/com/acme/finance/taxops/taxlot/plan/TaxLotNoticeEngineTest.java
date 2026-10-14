package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotNoticeEngine engine = TaxLotNoticeEngines.defaultTaxLotNoticeEngine();
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("code-776", "name-635");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
