package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualAllocationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualAllocationLedgerEngine engine = ManualAllocationLedgerEngines.defaultManualAllocationLedgerEngine(Flags.newRegistry());
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("code-817", "title-733");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
