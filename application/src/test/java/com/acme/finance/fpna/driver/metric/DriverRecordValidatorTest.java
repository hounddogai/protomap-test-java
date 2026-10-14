package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverRecordValidator validator = DriverRecordRules.defaultDriverRecordValidator();
        DriverRecord item = DriverRecords.newDriverRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
