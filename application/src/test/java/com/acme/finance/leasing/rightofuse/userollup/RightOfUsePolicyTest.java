package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUsePolicyTest {
    @Test
    void startsInNew() {
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("code-373", "title-650");
        assertEquals(RightOfUsePolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("code-373", "title-650");
        try {
            item.moveTo(RightOfUsePolicyStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUsePolicyStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("code-373", "title-650");
        item.setStatus(RightOfUsePolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUsePolicyStatus.NEW), "move");
    }
}
