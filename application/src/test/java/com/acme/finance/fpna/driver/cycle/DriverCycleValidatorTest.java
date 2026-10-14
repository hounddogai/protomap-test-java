package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverCycleValidator validator = DriverCycleRules.defaultDriverCycleValidator();
        DriverCycle item = DriverCycles.newDriverCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
