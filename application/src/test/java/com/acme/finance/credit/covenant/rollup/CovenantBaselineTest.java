package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantBaselineTest {
    @Test
    void startsInProposed() {
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("code-113", "name-578");
        assertEquals(CovenantBaselineStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("code-113", "name-578");
        try {
            item.moveTo(CovenantBaselineStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantBaselineStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("code-113", "name-578");
        item.setStatus(CovenantBaselineStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantBaselineStatus.PROPOSED), "move");
    }
}
