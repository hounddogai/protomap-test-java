package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureExceptionEngine engine = ExposureExceptionEngines.defaultExposureExceptionEngine(Flags.newRegistry());
        ExposureException item = ExposureExceptions.newExposureException("code-938", "title-576");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
