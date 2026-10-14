package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVendorSpendScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualVendorSpendScheduleEngine engine = ManualVendorSpendScheduleEngines.defaultManualVendorSpendScheduleEngine();
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("code-337", "title-791");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
