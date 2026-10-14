package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedFilingBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedFilingBaselineEngine engine = BatchedFilingBaselineEngines.defaultBatchedFilingBaselineEngine(Flags.newRegistry());
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("code-727", "name-542");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
