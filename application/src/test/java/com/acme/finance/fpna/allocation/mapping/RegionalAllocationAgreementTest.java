package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationAgreementTest {
    @Test
    void startsInOpen() {
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("code-727", "label-207");
        assertEquals(RegionalAllocationAgreementStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("code-727", "label-207");
        try {
            item.moveTo(RegionalAllocationAgreementStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAllocationAgreementStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("code-727", "label-207");
        item.setStatus(RegionalAllocationAgreementStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAllocationAgreementStatus.OPEN), "move");
    }
}
