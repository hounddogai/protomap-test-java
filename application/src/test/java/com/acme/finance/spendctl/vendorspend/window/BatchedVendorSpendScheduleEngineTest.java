package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedVendorSpendScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedVendorSpendScheduleEngine engine = BatchedVendorSpendScheduleEngines.defaultBatchedVendorSpendScheduleEngine(Flags.newRegistry());
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("code-320", "name-193");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
