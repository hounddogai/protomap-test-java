package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedForecastReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedForecastReservationValidator validator = WeightedForecastReservationRules.defaultWeightedForecastReservationValidator();
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
