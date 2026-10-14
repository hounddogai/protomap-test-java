package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionQuotaTest {
    @Test
    void startsInProposed() {
        DistributionQuota item = DistributionQuotas.newDistributionQuota("code-985", "label-791");
        assertEquals(DistributionQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DistributionQuota item = DistributionQuotas.newDistributionQuota("code-985", "label-791");
        try {
            item.moveTo(DistributionQuotaStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionQuotaStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DistributionQuota item = DistributionQuotas.newDistributionQuota("code-985", "label-791");
        item.setStatus(DistributionQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionQuotaStatus.PROPOSED), "move");
    }
}
