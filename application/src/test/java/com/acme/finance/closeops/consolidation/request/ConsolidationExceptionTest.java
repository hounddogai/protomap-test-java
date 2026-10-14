package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationExceptionTest {
    @Test
    void startsInOpen() {
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("code-625", "label-130");
        assertEquals(ConsolidationExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("code-625", "label-130");
        try {
            item.moveTo(ConsolidationExceptionStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationExceptionStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("code-625", "label-130");
        item.setStatus(ConsolidationExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationExceptionStatus.OPEN), "move");
    }
}
