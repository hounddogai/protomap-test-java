package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedAmortizationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedAmortizationSummaryEngine engine = BatchedAmortizationSummaryEngines.defaultBatchedAmortizationSummaryEngine(Flags.newRegistry());
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("code-410", "label-637");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
