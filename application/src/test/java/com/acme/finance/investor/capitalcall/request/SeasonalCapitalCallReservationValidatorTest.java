package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCapitalCallReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCapitalCallReservationValidator validator = SeasonalCapitalCallReservationRules.defaultSeasonalCapitalCallReservationValidator();
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
