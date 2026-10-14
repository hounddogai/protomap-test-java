package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingVarianceTest {
    @Test
    void startsInOpen() {
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("code-460", "name-154");
        assertEquals(StrictFilingVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("code-460", "name-154");
        try {
            item.moveTo(StrictFilingVarianceStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictFilingVarianceStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("code-460", "name-154");
        item.setStatus(StrictFilingVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictFilingVarianceStatus.OPEN), "move");
    }
}
