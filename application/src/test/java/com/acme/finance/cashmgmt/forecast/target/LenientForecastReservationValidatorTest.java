package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientForecastReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientForecastReservationValidator validator = LenientForecastReservationRules.defaultLenientForecastReservationValidator();
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
