package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingAgreementTest {
    @Test
    void startsInRequested() {
        RatingAgreement item = RatingAgreements.newRatingAgreement("code-768", "name-877");
        assertEquals(RatingAgreementStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RatingAgreement item = RatingAgreements.newRatingAgreement("code-768", "name-877");
        try {
            item.moveTo(RatingAgreementStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingAgreementStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RatingAgreement item = RatingAgreements.newRatingAgreement("code-768", "name-877");
        item.setStatus(RatingAgreementStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingAgreementStatus.REQUESTED), "move");
    }
}
