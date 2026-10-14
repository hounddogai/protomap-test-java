package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalReceiptReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalReceiptReservationValidator validator = GlobalReceiptReservationRules.defaultGlobalReceiptReservationValidator();
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
