package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRecordTest {
    @Test
    void startsInProposed() {
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("code-906", "label-586");
        assertEquals(GlobalSpendLimitRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("code-906", "label-586");
        try {
            item.moveTo(GlobalSpendLimitRecordStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalSpendLimitRecordStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("code-906", "label-586");
        item.setStatus(GlobalSpendLimitRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalSpendLimitRecordStatus.PROPOSED), "move");
    }
}
