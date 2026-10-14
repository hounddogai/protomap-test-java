package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionVarianceTest {
    @Test
    void startsInOpen() {
        SubmissionVariance item = SubmissionVariances.newSubmissionVariance("code-737", "label-897");
        assertEquals(SubmissionVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        SubmissionVariance item = SubmissionVariances.newSubmissionVariance("code-737", "label-897");
        try {
            item.moveTo(SubmissionVarianceStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionVarianceStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SubmissionVariance item = SubmissionVariances.newSubmissionVariance("code-737", "label-897");
        item.setStatus(SubmissionVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionVarianceStatus.OPEN), "move");
    }
}
