package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingRecordEngine engine = FilingRecordEngines.defaultFilingRecordEngine(Flags.newRegistry());
        FilingRecord item = FilingRecords.newFilingRecord("code-844", "label-739");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
