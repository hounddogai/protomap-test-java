package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantRequestTest {
    @Test
    void startsInCreated() {
        CovenantRequest item = CovenantRequests.newCovenantRequest("code-227", "label-198");
        assertEquals(CovenantRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CovenantRequest item = CovenantRequests.newCovenantRequest("code-227", "label-198");
        try {
            item.moveTo(CovenantRequestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantRequestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CovenantRequest item = CovenantRequests.newCovenantRequest("code-227", "label-198");
        item.setStatus(CovenantRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantRequestStatus.CREATED), "move");
    }
}
