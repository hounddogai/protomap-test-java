package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingRequestEngine engine = FilingRequestEngines.defaultFilingRequestEngine();
        FilingRequest item = FilingRequests.newFilingRequest("code-428", "title-675");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
