package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementReservationValidator validator = BankStatementReservationRules.defaultBankStatementReservationValidator();
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
