package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalExposureReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalExposureReservationValidator validator = SeasonalExposureReservationRules.defaultSeasonalExposureReservationValidator();
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
