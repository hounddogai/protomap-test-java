package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedForecastAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedForecastAuditEngine engine = CappedForecastAuditEngines.defaultCappedForecastAuditEngine(Flags.newRegistry());
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("code-866", "name-906");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
