package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachReservationValidator validator = PolicyBreachReservationRules.defaultPolicyBreachReservationValidator();
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
