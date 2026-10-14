package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundExceptionTest {
    @Test
    void startsInCreated() {
        FundException item = FundExceptions.newFundException("code-800", "label-48");
        assertEquals(FundExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        FundException item = FundExceptions.newFundException("code-800", "label-48");
        try {
            item.moveTo(FundExceptionStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundExceptionStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FundException item = FundExceptions.newFundException("code-800", "label-48");
        item.setStatus(FundExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundExceptionStatus.CREATED), "move");
    }
}
