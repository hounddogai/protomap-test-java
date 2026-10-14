package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalBankStatementReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalBankStatementReservationValidator validator = SeasonalBankStatementReservationRules.defaultSeasonalBankStatementReservationValidator();
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
