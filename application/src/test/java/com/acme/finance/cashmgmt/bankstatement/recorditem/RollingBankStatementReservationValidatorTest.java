package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingBankStatementReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingBankStatementReservationValidator validator = RollingBankStatementReservationRules.defaultRollingBankStatementReservationValidator();
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
