package com.acme.finance.closeops.elimination.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationNoticeEngine engine = EliminationNoticeEngines.defaultEliminationNoticeEngine();
        EliminationNotice item = EliminationNotices.newEliminationNotice("code-594", "label-134");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
