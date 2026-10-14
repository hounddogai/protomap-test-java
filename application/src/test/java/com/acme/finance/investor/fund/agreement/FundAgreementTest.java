package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundAgreementTest {
    @Test
    void startsInPlanned() {
        FundAgreement item = FundAgreements.newFundAgreement("code-150", "title-189");
        assertEquals(FundAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        FundAgreement item = FundAgreements.newFundAgreement("code-150", "title-189");
        try {
            item.moveTo(FundAgreementStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundAgreementStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FundAgreement item = FundAgreements.newFundAgreement("code-150", "title-189");
        item.setStatus(FundAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundAgreementStatus.PLANNED), "move");
    }
}
