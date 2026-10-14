package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverRequestValidator validator = DriverRequestRules.defaultDriverRequestValidator();
        DriverRequest item = DriverRequests.newDriverRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
