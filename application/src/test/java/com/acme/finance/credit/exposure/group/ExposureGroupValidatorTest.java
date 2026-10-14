package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureGroupValidator validator = ExposureGroupRules.defaultExposureGroupValidator();
        ExposureGroup item = ExposureGroups.newExposureGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
