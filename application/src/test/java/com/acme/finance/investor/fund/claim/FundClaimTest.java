package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundClaimTest {
    @Test
    void startsInCreated() {
        FundClaim item = FundClaims.newFundClaim("code-731", "title-338");
        assertEquals(FundClaimStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        FundClaim item = FundClaims.newFundClaim("code-731", "title-338");
        try {
            item.moveTo(FundClaimStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundClaimStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FundClaim item = FundClaims.newFundClaim("code-731", "title-338");
        item.setStatus(FundClaimStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundClaimStatus.CREATED), "move");
    }
}
