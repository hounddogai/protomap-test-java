package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundMappingTest {
    @Test
    void startsInProposed() {
        FundMapping item = FundMappings.newFundMapping("code-390", "label-448");
        assertEquals(FundMappingStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FundMapping item = FundMappings.newFundMapping("code-390", "label-448");
        try {
            item.moveTo(FundMappingStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundMappingStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FundMapping item = FundMappings.newFundMapping("code-390", "label-448");
        item.setStatus(FundMappingStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundMappingStatus.PROPOSED), "move");
    }
}
