package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentPreferenceTest {
    @Test
    void startsInCreated() {
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("code-218", "title-622");
        assertEquals(CommitmentPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("code-218", "title-622");
        try {
            item.moveTo(CommitmentPreferenceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentPreferenceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("code-218", "title-622");
        item.setStatus(CommitmentPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentPreferenceStatus.CREATED), "move");
    }
}
