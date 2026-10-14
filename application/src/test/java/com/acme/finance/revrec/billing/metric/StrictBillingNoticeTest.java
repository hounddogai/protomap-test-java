package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBillingNoticeTest {
    @Test
    void startsInProposed() {
        StrictBillingNotice item = StrictBillingNotices.newStrictBillingNotice("code-632", "label-110");
        assertEquals(StrictBillingNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StrictBillingNotice item = StrictBillingNotices.newStrictBillingNotice("code-632", "label-110");
        try {
            item.moveTo(StrictBillingNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictBillingNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictBillingNotice item = StrictBillingNotices.newStrictBillingNotice("code-632", "label-110");
        item.setStatus(StrictBillingNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictBillingNoticeStatus.PROPOSED), "move");
    }
}
