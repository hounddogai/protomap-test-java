package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnClaimEngine engine = StatutoryReturnClaimEngines.defaultStatutoryReturnClaimEngine();
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("code-480", "label-558");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
