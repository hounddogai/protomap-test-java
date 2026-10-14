package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CreditLineLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineLedgerEngine engine = CreditLineLedgerEngines.defaultCreditLineLedgerEngine(Flags.newRegistry());
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("code-455", "name-955");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
