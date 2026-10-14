package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFilingAgreementTest {
    @Test
    void startsInCreated() {
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("code-799", "name-14");
        assertEquals(TieredFilingAgreementStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("code-799", "name-14");
        try {
            item.moveTo(TieredFilingAgreementStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredFilingAgreementStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("code-799", "name-14");
        item.setStatus(TieredFilingAgreementStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredFilingAgreementStatus.CREATED), "move");
    }
}
