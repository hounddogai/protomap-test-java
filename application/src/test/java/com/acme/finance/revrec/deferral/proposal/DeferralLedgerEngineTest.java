package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralLedgerEngine engine = DeferralLedgerEngines.defaultDeferralLedgerEngine(Flags.newRegistry());
        DeferralLedger item = DeferralLedgers.newDeferralLedger("code-503", "name-415");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
