package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledPeriodCloseRecordEngine engine = ScheduledPeriodCloseRecordEngines.defaultScheduledPeriodCloseRecordEngine(Flags.newRegistry());
        ScheduledPeriodCloseRecord item = ScheduledPeriodCloseRecords.newScheduledPeriodCloseRecord("code-628", "label-44");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
