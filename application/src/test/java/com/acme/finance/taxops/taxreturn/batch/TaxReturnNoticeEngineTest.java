package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxReturnNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnNoticeEngine engine = TaxReturnNoticeEngines.defaultTaxReturnNoticeEngine(Flags.newRegistry());
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("code-105", "name-384");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
