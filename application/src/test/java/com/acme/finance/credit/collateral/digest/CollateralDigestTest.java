package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralDigestTest {
    @Test
    void startsInCreated() {
        CollateralDigest item = CollateralDigests.newCollateralDigest("code-401", "title-965");
        assertEquals(CollateralDigestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CollateralDigest item = CollateralDigests.newCollateralDigest("code-401", "title-965");
        try {
            item.moveTo(CollateralDigestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralDigestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CollateralDigest item = CollateralDigests.newCollateralDigest("code-401", "title-965");
        item.setStatus(CollateralDigestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralDigestStatus.CREATED), "move");
    }
}
