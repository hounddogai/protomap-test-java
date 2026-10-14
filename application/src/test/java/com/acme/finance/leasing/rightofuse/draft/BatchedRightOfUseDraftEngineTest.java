package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedRightOfUseDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedRightOfUseDraftEngine engine = BatchedRightOfUseDraftEngines.defaultBatchedRightOfUseDraftEngine(Flags.newRegistry());
        BatchedRightOfUseDraft item = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft("code-335", "title-913");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
