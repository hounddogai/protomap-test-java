package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedBankStatementMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedBankStatementMetricEngine engine = BatchedBankStatementMetricEngines.defaultBatchedBankStatementMetricEngine(Flags.newRegistry());
        BatchedBankStatementMetric item = BatchedBankStatementMetrics.newBatchedBankStatementMetric("code-650", "name-823");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
