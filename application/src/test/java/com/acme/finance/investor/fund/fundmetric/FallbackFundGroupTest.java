package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFundGroupTest {
    @Test
    void startsInCreated() {
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("code-245", "title-851");
        assertEquals(FallbackFundGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("code-245", "title-851");
        try {
            item.moveTo(FallbackFundGroupStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackFundGroupStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("code-245", "title-851");
        item.setStatus(FallbackFundGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackFundGroupStatus.CREATED), "move");
    }
}
