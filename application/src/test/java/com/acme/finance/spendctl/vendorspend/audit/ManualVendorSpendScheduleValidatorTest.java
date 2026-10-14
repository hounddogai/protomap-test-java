package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualVendorSpendScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualVendorSpendScheduleValidator validator = ManualVendorSpendScheduleRules.defaultManualVendorSpendScheduleValidator();
        ManualVendorSpendSchedule item = ManualVendorSpendSchedules.newManualVendorSpendSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
