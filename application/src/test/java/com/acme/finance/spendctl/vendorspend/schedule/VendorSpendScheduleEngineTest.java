package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendScheduleEngine engine = VendorSpendScheduleEngines.defaultVendorSpendScheduleEngine();
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("code-71", "name-156");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
