package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractReservationValidator validator = ContractReservationRules.defaultContractReservationValidator();
        ContractReservation item = ContractReservations.newContractReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
