package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundPreferenceTest {
    @Test
    void startsInRequested() {
        FundPreference item = FundPreferences.newFundPreference("code-163", "name-792");
        assertEquals(FundPreferenceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FundPreference item = FundPreferences.newFundPreference("code-163", "name-792");
        try {
            item.moveTo(FundPreferenceStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundPreferenceStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FundPreference item = FundPreferences.newFundPreference("code-163", "name-792");
        item.setStatus(FundPreferenceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundPreferenceStatus.REQUESTED), "move");
    }
}
