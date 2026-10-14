package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePricePolicyTest {
    @Test
    void startsInDraft() {
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("code-244", "name-643");
        assertEquals(StandalonePricePolicyStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("code-244", "name-643");
        try {
            item.moveTo(StandalonePricePolicyStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePricePolicyStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("code-244", "name-643");
        item.setStatus(StandalonePricePolicyStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePricePolicyStatus.DRAFT), "move");
    }
}
