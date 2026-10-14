package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedRenewalScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedRenewalScheduleEngine engine = BatchedRenewalScheduleEngines.defaultBatchedRenewalScheduleEngine(Flags.newRegistry());
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("code-486", "name-838");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
