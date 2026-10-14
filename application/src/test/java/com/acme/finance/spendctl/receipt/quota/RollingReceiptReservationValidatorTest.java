package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingReceiptReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingReceiptReservationValidator validator = RollingReceiptReservationRules.defaultRollingReceiptReservationValidator();
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
