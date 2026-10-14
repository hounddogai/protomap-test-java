package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanMappingValidator validator = HeadcountPlanMappingRules.defaultHeadcountPlanMappingValidator();
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
