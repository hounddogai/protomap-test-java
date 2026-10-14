package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveCommitmentLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCommitmentLedgerEngine engine = AdaptiveCommitmentLedgerEngines.defaultAdaptiveCommitmentLedgerEngine(Flags.newRegistry());
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("code-943", "label-434");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
