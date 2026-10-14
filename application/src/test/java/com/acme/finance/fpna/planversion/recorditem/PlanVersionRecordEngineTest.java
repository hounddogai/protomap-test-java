package com.acme.finance.fpna.planversion.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionRecordEngine engine = PlanVersionRecordEngines.defaultPlanVersionRecordEngine();
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("code-895", "title-336");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
