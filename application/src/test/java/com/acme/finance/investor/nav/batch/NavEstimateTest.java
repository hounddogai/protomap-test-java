package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavEstimateTest {
    @Test
    void startsInProposed() {
        NavEstimate item = NavEstimates.newNavEstimate("code-603", "name-306");
        assertEquals(NavEstimateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        NavEstimate item = NavEstimates.newNavEstimate("code-603", "name-306");
        try {
            item.moveTo(NavEstimateStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavEstimateStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        NavEstimate item = NavEstimates.newNavEstimate("code-603", "name-306");
        item.setStatus(NavEstimateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavEstimateStatus.PROPOSED), "move");
    }
}
