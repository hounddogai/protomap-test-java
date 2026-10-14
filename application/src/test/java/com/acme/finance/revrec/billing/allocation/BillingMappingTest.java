package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingMappingTest {
    @Test
    void startsInRequested() {
        BillingMapping item = BillingMappings.newBillingMapping("code-504", "name-541");
        assertEquals(BillingMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        BillingMapping item = BillingMappings.newBillingMapping("code-504", "name-541");
        try {
            item.moveTo(BillingMappingStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingMappingStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingMapping item = BillingMappings.newBillingMapping("code-504", "name-541");
        item.setStatus(BillingMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingMappingStatus.REQUESTED), "move");
    }
}
