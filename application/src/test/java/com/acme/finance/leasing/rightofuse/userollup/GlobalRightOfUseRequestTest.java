package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseRequestTest {
    @Test
    void startsInPlanned() {
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("code-972", "label-421");
        assertEquals(GlobalRightOfUseRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("code-972", "label-421");
        try {
            item.moveTo(GlobalRightOfUseRequestStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalRightOfUseRequestStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("code-972", "label-421");
        item.setStatus(GlobalRightOfUseRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalRightOfUseRequestStatus.PLANNED), "move");
    }
}
