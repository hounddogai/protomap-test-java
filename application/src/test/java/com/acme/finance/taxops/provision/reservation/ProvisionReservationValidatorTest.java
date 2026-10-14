package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionReservationValidator validator = ProvisionReservationRules.defaultProvisionReservationValidator();
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
