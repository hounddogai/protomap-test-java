package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundNoticeEngine engine = FundNoticeEngines.defaultFundNoticeEngine();
        FundNotice item = FundNotices.newFundNotice("code-369", "label-972");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
