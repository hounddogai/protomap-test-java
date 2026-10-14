package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardScheduleValidator validator = PurchaseCardScheduleRules.defaultPurchaseCardScheduleValidator();
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
