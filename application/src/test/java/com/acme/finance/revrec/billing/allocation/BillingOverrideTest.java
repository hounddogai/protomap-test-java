package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingOverrideTest {
    @Test
    void startsInRequested() {
        BillingOverride item = BillingOverrides.newBillingOverride("code-809", "name-288");
        assertEquals(BillingOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BillingOverride item = BillingOverrides.newBillingOverride("code-809", "name-288");
        try {
            item.moveTo(BillingOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingOverride item = BillingOverrides.newBillingOverride("code-809", "name-288");
        item.setStatus(BillingOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingOverrideStatus.REQUESTED), "move");
    }
}
