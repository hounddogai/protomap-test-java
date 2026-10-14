package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentPreferenceEngine engine = CommitmentPreferenceEngines.defaultCommitmentPreferenceEngine(Flags.newRegistry());
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("code-218", "title-622");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
