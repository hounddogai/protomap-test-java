package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRequestTest {
    @Test
    void startsInCreated() {
        FilingRequest item = FilingRequests.newFilingRequest("code-428", "title-675");
        assertEquals(FilingRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        FilingRequest item = FilingRequests.newFilingRequest("code-428", "title-675");
        try {
            item.moveTo(FilingRequestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingRequestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FilingRequest item = FilingRequests.newFilingRequest("code-428", "title-675");
        item.setStatus(FilingRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingRequestStatus.CREATED), "move");
    }
}
