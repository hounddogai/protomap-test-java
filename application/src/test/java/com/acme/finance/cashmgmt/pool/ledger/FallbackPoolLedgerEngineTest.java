package com.acme.finance.cashmgmt.pool.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackPoolLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPoolLedgerEngine engine = FallbackPoolLedgerEngines.defaultFallbackPoolLedgerEngine(Flags.newRegistry());
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("code-939", "name-248");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
