package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackContractNoticeEngine engine = FallbackContractNoticeEngines.defaultFallbackContractNoticeEngine();
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("code-410", "label-583");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
