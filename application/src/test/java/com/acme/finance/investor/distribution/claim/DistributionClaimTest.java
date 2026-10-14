package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionClaimTest {
    @Test
    void startsInCreated() {
        DistributionClaim item = DistributionClaims.newDistributionClaim("code-323", "name-291");
        assertEquals(DistributionClaimStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        DistributionClaim item = DistributionClaims.newDistributionClaim("code-323", "name-291");
        try {
            item.moveTo(DistributionClaimStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionClaimStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DistributionClaim item = DistributionClaims.newDistributionClaim("code-323", "name-291");
        item.setStatus(DistributionClaimStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionClaimStatus.CREATED), "move");
    }
}
