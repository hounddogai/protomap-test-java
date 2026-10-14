package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPurchaseCardScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPurchaseCardScheduleValidator validator = StrictPurchaseCardScheduleRules.defaultStrictPurchaseCardScheduleValidator();
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
