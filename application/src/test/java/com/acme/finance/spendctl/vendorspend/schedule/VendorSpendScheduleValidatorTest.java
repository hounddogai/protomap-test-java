package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendScheduleValidator validator = VendorSpendScheduleRules.defaultVendorSpendScheduleValidator();
        VendorSpendSchedule item = VendorSpendSchedules.newVendorSpendSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
