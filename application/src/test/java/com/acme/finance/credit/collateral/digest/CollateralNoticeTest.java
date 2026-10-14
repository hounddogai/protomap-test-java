package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralNoticeTest {
    @Test
    void startsInOpen() {
        CollateralNotice item = CollateralNotices.newCollateralNotice("code-612", "label-117");
        assertEquals(CollateralNoticeStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CollateralNotice item = CollateralNotices.newCollateralNotice("code-612", "label-117");
        try {
            item.moveTo(CollateralNoticeStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralNoticeStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CollateralNotice item = CollateralNotices.newCollateralNotice("code-612", "label-117");
        item.setStatus(CollateralNoticeStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralNoticeStatus.OPEN), "move");
    }
}
