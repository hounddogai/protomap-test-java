package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationClaimEngine engine = ConsolidationClaimEngines.defaultConsolidationClaimEngine();
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("code-357", "title-684");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
