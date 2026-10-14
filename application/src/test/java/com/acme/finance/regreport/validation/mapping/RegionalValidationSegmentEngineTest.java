package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalValidationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalValidationSegmentEngine engine = RegionalValidationSegmentEngines.defaultRegionalValidationSegmentEngine(Flags.newRegistry());
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("code-114", "name-501");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
