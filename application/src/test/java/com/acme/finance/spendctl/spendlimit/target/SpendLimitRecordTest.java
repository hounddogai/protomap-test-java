package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitRecordTest {
    @Test
    void startsInOpen() {
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("code-966", "title-973");
        assertEquals(SpendLimitRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("code-966", "title-973");
        try {
            item.moveTo(SpendLimitRecordStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitRecordStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("code-966", "title-973");
        item.setStatus(SpendLimitRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitRecordStatus.OPEN), "move");
    }
}
