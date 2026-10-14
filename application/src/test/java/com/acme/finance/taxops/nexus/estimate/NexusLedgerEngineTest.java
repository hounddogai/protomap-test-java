package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NexusLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusLedgerEngine engine = NexusLedgerEngines.defaultNexusLedgerEngine(Flags.newRegistry());
        NexusLedger item = NexusLedgers.newNexusLedger("code-22", "title-690");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
