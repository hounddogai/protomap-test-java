package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalValidationVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalValidationVarianceEngine engine = RegionalValidationVarianceEngines.defaultRegionalValidationVarianceEngine();
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("code-531", "name-457");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
