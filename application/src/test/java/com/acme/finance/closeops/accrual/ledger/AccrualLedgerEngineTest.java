package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualLedgerEngine engine = AccrualLedgerEngines.defaultAccrualLedgerEngine(Flags.newRegistry());
        AccrualLedger item = AccrualLedgers.newAccrualLedger("code-552", "title-730");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
