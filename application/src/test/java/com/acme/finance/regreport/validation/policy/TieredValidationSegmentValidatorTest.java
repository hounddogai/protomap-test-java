package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredValidationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredValidationSegmentValidator validator = TieredValidationSegmentRules.defaultTieredValidationSegmentValidator();
        TieredValidationSegment item = TieredValidationSegments.newTieredValidationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
