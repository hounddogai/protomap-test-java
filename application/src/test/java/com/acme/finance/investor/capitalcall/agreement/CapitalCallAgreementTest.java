package com.acme.finance.investor.capitalcall.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAgreementTest {
    @Test
    void startsInIdle() {
        CapitalCallAgreement item = CapitalCallAgreements.newCapitalCallAgreement("code-791", "name-922");
        assertEquals(CapitalCallAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CapitalCallAgreement item = CapitalCallAgreements.newCapitalCallAgreement("code-791", "name-922");
        try {
            item.moveTo(CapitalCallAgreementStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallAgreementStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CapitalCallAgreement item = CapitalCallAgreements.newCapitalCallAgreement("code-791", "name-922");
        item.setStatus(CapitalCallAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallAgreementStatus.IDLE), "move");
    }
}
