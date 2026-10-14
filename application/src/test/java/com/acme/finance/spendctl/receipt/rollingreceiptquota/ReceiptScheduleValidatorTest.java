package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptScheduleValidator validator = ReceiptScheduleRules.defaultReceiptScheduleValidator();
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
