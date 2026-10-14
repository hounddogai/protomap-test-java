package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentSummaryTest {
    @Test
    void startsInCreated() {
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("code-546", "title-576");
        assertEquals(CommitmentSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("code-546", "title-576");
        try {
            item.moveTo(CommitmentSummaryStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentSummaryStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("code-546", "title-576");
        item.setStatus(CommitmentSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentSummaryStatus.CREATED), "move");
    }
}
