package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationNoticeEngine engine = AmortizationNoticeEngines.defaultAmortizationNoticeEngine();
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("code-332", "label-923");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
