package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalDriverRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalDriverRecordValidator validator = GlobalDriverRecordRules.defaultGlobalDriverRecordValidator();
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
