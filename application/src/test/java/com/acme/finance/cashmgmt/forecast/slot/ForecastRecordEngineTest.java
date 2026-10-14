package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastRecordEngine engine = ForecastRecordEngines.defaultForecastRecordEngine();
        ForecastRecord item = ForecastRecords.newForecastRecord("code-640", "title-273");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
