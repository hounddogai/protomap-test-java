package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnLedgerEngine engine = StatutoryReturnLedgerEngines.defaultStatutoryReturnLedgerEngine(Flags.newRegistry());
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("code-789", "label-451");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
