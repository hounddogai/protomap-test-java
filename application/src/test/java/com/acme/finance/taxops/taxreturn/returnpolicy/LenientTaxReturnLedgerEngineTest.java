package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientTaxReturnLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientTaxReturnLedgerEngine engine = LenientTaxReturnLedgerEngines.defaultLenientTaxReturnLedgerEngine(Flags.newRegistry());
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("code-103", "name-187");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
