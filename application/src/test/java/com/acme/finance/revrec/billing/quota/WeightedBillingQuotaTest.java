package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedBillingQuotaTest {
    @Test
    void startsInOpen() {
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("code-152", "name-163");
        assertEquals(WeightedBillingQuotaStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("code-152", "name-163");
        try {
            item.moveTo(WeightedBillingQuotaStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedBillingQuotaStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("code-152", "name-163");
        item.setStatus(WeightedBillingQuotaStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedBillingQuotaStatus.OPEN), "move");
    }
}
