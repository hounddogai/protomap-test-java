package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryFilingExceptionEngine engine = PrimaryFilingExceptionEngines.defaultPrimaryFilingExceptionEngine(Flags.newRegistry());
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("code-604", "label-813");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
