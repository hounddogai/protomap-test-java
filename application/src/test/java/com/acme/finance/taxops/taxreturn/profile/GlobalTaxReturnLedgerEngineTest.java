package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalTaxReturnLedgerEngine engine = GlobalTaxReturnLedgerEngines.defaultGlobalTaxReturnLedgerEngine();
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("code-968", "label-547");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
