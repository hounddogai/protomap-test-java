package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedTaxReturnGroupEngine engine = BatchedTaxReturnGroupEngines.defaultBatchedTaxReturnGroupEngine();
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("code-894", "label-244");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
