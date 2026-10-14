package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionQuotaTest {
    @Test
    void startsInDraft() {
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("code-155", "label-423");
        assertEquals(SubmissionQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("code-155", "label-423");
        try {
            item.moveTo(SubmissionQuotaStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionQuotaStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("code-155", "label-423");
        item.setStatus(SubmissionQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionQuotaStatus.DRAFT), "move");
    }
}
