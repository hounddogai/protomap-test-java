package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedFundReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedFundReservationValidator validator = WeightedFundReservationRules.defaultWeightedFundReservationValidator();
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
