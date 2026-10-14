package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedExposureBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedExposureBundleEngine engine = BatchedExposureBundleEngines.defaultBatchedExposureBundleEngine(Flags.newRegistry());
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("code-770", "name-692");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
