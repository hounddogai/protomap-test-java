package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackContractRecordEngine engine = FallbackContractRecordEngines.defaultFallbackContractRecordEngine();
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("code-795", "name-792");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
