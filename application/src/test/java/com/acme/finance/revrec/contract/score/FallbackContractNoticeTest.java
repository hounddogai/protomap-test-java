package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractNoticeTest {
    @Test
    void startsInProposed() {
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("code-410", "label-583");
        assertEquals(FallbackContractNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("code-410", "label-583");
        try {
            item.moveTo(FallbackContractNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackContractNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("code-410", "label-583");
        item.setStatus(FallbackContractNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackContractNoticeStatus.PROPOSED), "move");
    }
}
