package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitRequestTest {
    @Test
    void startsInProposed() {
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("code-34", "title-548");
        assertEquals(SpendLimitRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("code-34", "title-548");
        try {
            item.moveTo(SpendLimitRequestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitRequestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("code-34", "title-548");
        item.setStatus(SpendLimitRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitRequestStatus.PROPOSED), "move");
    }
}
