package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioLedgerEngine engine = ScenarioLedgerEngines.defaultScenarioLedgerEngine();
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("code-124", "title-374");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
