package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBillingSlotTest {
    @Test
    void startsInCreated() {
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("code-85", "title-103");
        assertEquals(StrictBillingSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("code-85", "title-103");
        try {
            item.moveTo(StrictBillingSlotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictBillingSlotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("code-85", "title-103");
        item.setStatus(StrictBillingSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictBillingSlotStatus.CREATED), "move");
    }
}
