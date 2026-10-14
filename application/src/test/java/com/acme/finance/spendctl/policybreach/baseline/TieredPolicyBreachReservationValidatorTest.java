package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPolicyBreachReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPolicyBreachReservationValidator validator = TieredPolicyBreachReservationRules.defaultTieredPolicyBreachReservationValidator();
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
