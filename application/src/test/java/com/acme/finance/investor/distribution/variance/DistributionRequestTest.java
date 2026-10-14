package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRequestTest {
    @Test
    void startsInProposed() {
        DistributionRequest item = DistributionRequests.newDistributionRequest("code-354", "label-27");
        assertEquals(DistributionRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        DistributionRequest item = DistributionRequests.newDistributionRequest("code-354", "label-27");
        try {
            item.moveTo(DistributionRequestStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionRequestStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DistributionRequest item = DistributionRequests.newDistributionRequest("code-354", "label-27");
        item.setStatus(DistributionRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionRequestStatus.PROPOSED), "move");
    }
}
