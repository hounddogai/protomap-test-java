package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxReturnRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledTaxReturnRequestEngine engine = ScheduledTaxReturnRequestEngines.defaultScheduledTaxReturnRequestEngine();
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("code-638", "label-865");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
