package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionVarianceTest {
    @Test
    void startsInOpen() {
        DistributionVariance item = DistributionVariances.newDistributionVariance("code-872", "name-450");
        assertEquals(DistributionVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DistributionVariance item = DistributionVariances.newDistributionVariance("code-872", "name-450");
        try {
            item.moveTo(DistributionVarianceStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionVarianceStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DistributionVariance item = DistributionVariances.newDistributionVariance("code-872", "name-450");
        item.setStatus(DistributionVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionVarianceStatus.OPEN), "move");
    }
}
