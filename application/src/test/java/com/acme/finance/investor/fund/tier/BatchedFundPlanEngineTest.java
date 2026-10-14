package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedFundPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedFundPlanEngine engine = BatchedFundPlanEngines.defaultBatchedFundPlanEngine(Flags.newRegistry());
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("code-766", "label-936");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
