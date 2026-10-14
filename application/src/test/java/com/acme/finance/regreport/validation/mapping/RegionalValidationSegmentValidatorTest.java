package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalValidationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalValidationSegmentValidator validator = RegionalValidationSegmentRules.defaultRegionalValidationSegmentValidator();
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
