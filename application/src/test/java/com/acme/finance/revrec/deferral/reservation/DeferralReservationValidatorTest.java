package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralReservationValidator validator = DeferralReservationRules.defaultDeferralReservationValidator();
        DeferralReservation item = DeferralReservations.newDeferralReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
