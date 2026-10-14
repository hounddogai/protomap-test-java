package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxReturnRequestTest {
    @Test
    void startsInCreated() {
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("code-638", "label-865");
        assertEquals(ScheduledTaxReturnRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("code-638", "label-865");
        try {
            item.moveTo(ScheduledTaxReturnRequestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledTaxReturnRequestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("code-638", "label-865");
        item.setStatus(ScheduledTaxReturnRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledTaxReturnRequestStatus.CREATED), "move");
    }
}
