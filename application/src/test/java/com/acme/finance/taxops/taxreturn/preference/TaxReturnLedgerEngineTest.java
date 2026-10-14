package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxReturnLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnLedgerEngine engine = TaxReturnLedgerEngines.defaultTaxReturnLedgerEngine(Flags.newRegistry());
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("code-521", "title-697");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
