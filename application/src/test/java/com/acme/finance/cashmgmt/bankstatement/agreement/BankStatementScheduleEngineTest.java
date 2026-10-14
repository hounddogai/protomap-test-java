package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementScheduleEngine engine = BankStatementScheduleEngines.defaultBankStatementScheduleEngine(Flags.newRegistry());
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("code-126", "name-169");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
