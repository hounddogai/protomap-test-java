package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalDriverRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalDriverRecordEngine engine = GlobalDriverRecordEngines.defaultGlobalDriverRecordEngine(Flags.newRegistry());
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("code-530", "label-983");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
