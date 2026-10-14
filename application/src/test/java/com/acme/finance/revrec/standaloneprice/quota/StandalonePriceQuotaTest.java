package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceQuotaTest {
    @Test
    void startsInProposed() {
        StandalonePriceQuota item = StandalonePriceQuotas.newStandalonePriceQuota("code-943", "label-641");
        assertEquals(StandalonePriceQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StandalonePriceQuota item = StandalonePriceQuotas.newStandalonePriceQuota("code-943", "label-641");
        try {
            item.moveTo(StandalonePriceQuotaStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceQuotaStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StandalonePriceQuota item = StandalonePriceQuotas.newStandalonePriceQuota("code-943", "label-641");
        item.setStatus(StandalonePriceQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceQuotaStatus.PROPOSED), "move");
    }
}
