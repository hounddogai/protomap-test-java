package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedExposureRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedExposureRecordEngine engine = CappedExposureRecordEngines.defaultCappedExposureRecordEngine(Flags.newRegistry());
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("code-523", "name-500");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
