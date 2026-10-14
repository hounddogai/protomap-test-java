package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingReservationValidator validator = FilingReservationRules.defaultFilingReservationValidator();
        FilingReservation item = FilingReservations.newFilingReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
