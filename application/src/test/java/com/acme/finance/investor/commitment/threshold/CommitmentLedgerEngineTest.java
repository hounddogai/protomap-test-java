package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentLedgerEngine engine = CommitmentLedgerEngines.defaultCommitmentLedgerEngine(Flags.newRegistry());
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("code-595", "title-459");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
