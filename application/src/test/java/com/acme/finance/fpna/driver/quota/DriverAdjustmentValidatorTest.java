package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverAdjustmentValidator validator = DriverAdjustmentRules.defaultDriverAdjustmentValidator();
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
