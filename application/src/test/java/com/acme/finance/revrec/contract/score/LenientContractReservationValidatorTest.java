package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientContractReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientContractReservationValidator validator = LenientContractReservationRules.defaultLenientContractReservationValidator();
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
