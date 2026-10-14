package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementScheduleTest {
    @Test
    void startsInRequested() {
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("code-126", "name-169");
        assertEquals(BankStatementScheduleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("code-126", "name-169");
        try {
            item.moveTo(BankStatementScheduleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementScheduleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("code-126", "name-169");
        item.setStatus(BankStatementScheduleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementScheduleStatus.REQUESTED), "move");
    }
}
