package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceTest {
    @Test
    void startsInCreated() {
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("code-734", "label-55");
        assertEquals(LegacyCapitalCallVarianceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("code-734", "label-55");
        try {
            item.moveTo(LegacyCapitalCallVarianceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCapitalCallVarianceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("code-734", "label-55");
        item.setStatus(LegacyCapitalCallVarianceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCapitalCallVarianceStatus.CREATED), "move");
    }
}
