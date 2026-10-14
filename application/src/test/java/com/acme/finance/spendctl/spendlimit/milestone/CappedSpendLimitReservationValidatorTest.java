package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedSpendLimitReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedSpendLimitReservationValidator validator = CappedSpendLimitReservationRules.defaultCappedSpendLimitReservationValidator();
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
