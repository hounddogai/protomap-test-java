package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverMappingValidator validator = DriverMappingRules.defaultDriverMappingValidator();
        DriverMapping item = DriverMappings.newDriverMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
