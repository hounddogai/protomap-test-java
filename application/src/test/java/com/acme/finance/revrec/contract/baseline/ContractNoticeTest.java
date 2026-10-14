package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractNoticeTest {
    @Test
    void startsInNew() {
        ContractNotice item = ContractNotices.newContractNotice("code-508", "name-693");
        assertEquals(ContractNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ContractNotice item = ContractNotices.newContractNotice("code-508", "name-693");
        try {
            item.moveTo(ContractNoticeStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractNoticeStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ContractNotice item = ContractNotices.newContractNotice("code-508", "name-693");
        item.setStatus(ContractNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractNoticeStatus.NEW), "move");
    }
}
