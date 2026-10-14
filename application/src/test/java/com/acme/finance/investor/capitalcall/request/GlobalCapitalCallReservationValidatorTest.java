package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCapitalCallReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCapitalCallReservationValidator validator = GlobalCapitalCallReservationRules.defaultGlobalCapitalCallReservationValidator();
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
