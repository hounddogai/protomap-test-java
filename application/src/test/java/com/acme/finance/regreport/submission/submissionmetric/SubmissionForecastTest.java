package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionForecastTest {
    @Test
    void startsInDraft() {
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("code-983", "label-160");
        assertEquals(SubmissionForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("code-983", "label-160");
        try {
            item.moveTo(SubmissionForecastStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionForecastStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("code-983", "label-160");
        item.setStatus(SubmissionForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionForecastStatus.DRAFT), "move");
    }
}
