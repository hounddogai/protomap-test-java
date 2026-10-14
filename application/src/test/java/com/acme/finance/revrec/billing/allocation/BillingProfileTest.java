package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingProfileTest {
    @Test
    void startsInOpen() {
        BillingProfile item = BillingProfiles.newBillingProfile("code-838", "label-566");
        assertEquals(BillingProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        BillingProfile item = BillingProfiles.newBillingProfile("code-838", "label-566");
        try {
            item.moveTo(BillingProfileStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingProfileStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BillingProfile item = BillingProfiles.newBillingProfile("code-838", "label-566");
        item.setStatus(BillingProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingProfileStatus.OPEN), "move");
    }
}
