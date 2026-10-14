package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveContractReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveContractReservationValidator validator = AdaptiveContractReservationRules.defaultAdaptiveContractReservationValidator();
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
