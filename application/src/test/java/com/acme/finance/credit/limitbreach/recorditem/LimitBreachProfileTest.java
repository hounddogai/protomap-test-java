package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachProfileTest {
    @Test
    void startsInRequested() {
        LimitBreachProfile item = LimitBreachProfiles.newLimitBreachProfile("code-493", "name-345");
        assertEquals(LimitBreachProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LimitBreachProfile item = LimitBreachProfiles.newLimitBreachProfile("code-493", "name-345");
        try {
            item.moveTo(LimitBreachProfileStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachProfileStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LimitBreachProfile item = LimitBreachProfiles.newLimitBreachProfile("code-493", "name-345");
        item.setStatus(LimitBreachProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachProfileStatus.REQUESTED), "move");
    }
}
