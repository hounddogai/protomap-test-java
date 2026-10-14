package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalOverrideTest {
    @Test
    void startsInCreated() {
        RenewalOverride item = RenewalOverrides.newRenewalOverride("code-40", "title-382");
        assertEquals(RenewalOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RenewalOverride item = RenewalOverrides.newRenewalOverride("code-40", "title-382");
        try {
            item.moveTo(RenewalOverrideStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalOverrideStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RenewalOverride item = RenewalOverrides.newRenewalOverride("code-40", "title-382");
        item.setStatus(RenewalOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalOverrideStatus.CREATED), "move");
    }
}
