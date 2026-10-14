package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentQuotaEngine engine = CommitmentQuotaEngines.defaultCommitmentQuotaEngine(Flags.newRegistry());
        CommitmentQuota item = CommitmentQuotas.newCommitmentQuota("code-162", "label-322");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
