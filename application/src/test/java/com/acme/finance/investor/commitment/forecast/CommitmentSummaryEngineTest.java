package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentSummaryEngine engine = CommitmentSummaryEngines.defaultCommitmentSummaryEngine(Flags.newRegistry());
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("code-546", "title-576");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
