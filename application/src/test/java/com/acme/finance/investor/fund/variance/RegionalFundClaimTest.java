package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalFundClaimTest {
    @Test
    void startsInCreated() {
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("code-935", "title-950");
        assertEquals(RegionalFundClaimStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("code-935", "title-950");
        try {
            item.moveTo(RegionalFundClaimStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalFundClaimStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("code-935", "title-950");
        item.setStatus(RegionalFundClaimStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalFundClaimStatus.CREATED), "move");
    }
}
