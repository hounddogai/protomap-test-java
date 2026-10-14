package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalJournalPolicyEngine engine = RegionalJournalPolicyEngines.defaultRegionalJournalPolicyEngine();
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("code-208", "name-568");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
