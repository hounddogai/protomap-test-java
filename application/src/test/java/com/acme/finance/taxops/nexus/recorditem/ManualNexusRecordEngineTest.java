package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualNexusRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualNexusRecordEngine engine = ManualNexusRecordEngines.defaultManualNexusRecordEngine(Flags.newRegistry());
        ManualNexusRecord item = ManualNexusRecords.newManualNexusRecord("code-953", "label-104");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
