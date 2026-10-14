package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundScheduleEngine engine = FundScheduleEngines.defaultFundScheduleEngine();
        FundSchedule item = FundSchedules.newFundSchedule("code-975", "label-388");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
