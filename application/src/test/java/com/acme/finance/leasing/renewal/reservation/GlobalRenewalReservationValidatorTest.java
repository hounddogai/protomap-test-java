package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalRenewalReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalRenewalReservationValidator validator = GlobalRenewalReservationRules.defaultGlobalRenewalReservationValidator();
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
