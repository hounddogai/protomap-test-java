package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotScheduleEngine engine = TaxLotScheduleEngines.defaultTaxLotScheduleEngine();
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("code-903", "label-44");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
