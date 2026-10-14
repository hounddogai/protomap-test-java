package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnRequestTest {
    @Test
    void startsInProposed() {
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("code-925", "title-855");
        assertEquals(SeasonalStatutoryReturnRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("code-925", "title-855");
        try {
            item.moveTo(SeasonalStatutoryReturnRequestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalStatutoryReturnRequestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("code-925", "title-855");
        item.setStatus(SeasonalStatutoryReturnRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalStatutoryReturnRequestStatus.PROPOSED), "move");
    }
}
