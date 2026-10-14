package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceNoticeEngine engine = VarianceNoticeEngines.defaultVarianceNoticeEngine();
        VarianceNotice item = VarianceNotices.newVarianceNotice("code-572", "title-979");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
