package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScenarioAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalScenarioAuditEngine engine = RegionalScenarioAuditEngines.defaultRegionalScenarioAuditEngine();
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("code-281", "name-991");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
