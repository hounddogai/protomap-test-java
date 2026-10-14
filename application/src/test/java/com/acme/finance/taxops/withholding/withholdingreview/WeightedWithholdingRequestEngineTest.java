package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedWithholdingRequestEngine engine = WeightedWithholdingRequestEngines.defaultWeightedWithholdingRequestEngine();
        WeightedWithholdingRequest item = WeightedWithholdingRequests.newWeightedWithholdingRequest("code-160", "title-659");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
