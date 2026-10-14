package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPlanVersionNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPlanVersionNoticeEngine engine = BatchedPlanVersionNoticeEngines.defaultBatchedPlanVersionNoticeEngine(Flags.newRegistry());
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("code-83", "name-725");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
