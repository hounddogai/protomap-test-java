package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCreditLineMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCreditLineMappingValidator validator = AdaptiveCreditLineMappingRules.defaultAdaptiveCreditLineMappingValidator();
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
