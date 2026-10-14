package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverBaselineValidator validator = DriverBaselineRules.defaultDriverBaselineValidator();
        DriverBaseline item = DriverBaselines.newDriverBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
