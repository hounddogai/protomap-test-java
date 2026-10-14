package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundDigestTest {
    @Test
    void startsInNew() {
        FundDigest item = FundDigests.newFundDigest("code-800", "title-793");
        assertEquals(FundDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        FundDigest item = FundDigests.newFundDigest("code-800", "title-793");
        try {
            item.moveTo(FundDigestStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundDigestStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FundDigest item = FundDigests.newFundDigest("code-800", "title-793");
        item.setStatus(FundDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundDigestStatus.NEW), "move");
    }
}
