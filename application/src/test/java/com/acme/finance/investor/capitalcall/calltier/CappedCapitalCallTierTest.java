package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCapitalCallTierTest {
    @Test
    void startsInCreated() {
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("code-189", "name-527");
        assertEquals(CappedCapitalCallTierStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("code-189", "name-527");
        try {
            item.moveTo(CappedCapitalCallTierStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedCapitalCallTierStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("code-189", "name-527");
        item.setStatus(CappedCapitalCallTierStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedCapitalCallTierStatus.CREATED), "move");
    }
}
