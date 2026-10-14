package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionAgreementTest {
    @Test
    void startsInNew() {
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("code-934", "title-419");
        assertEquals(SubmissionAgreementStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("code-934", "title-419");
        try {
            item.moveTo(SubmissionAgreementStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionAgreementStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("code-934", "title-419");
        item.setStatus(SubmissionAgreementStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionAgreementStatus.NEW), "move");
    }
}
