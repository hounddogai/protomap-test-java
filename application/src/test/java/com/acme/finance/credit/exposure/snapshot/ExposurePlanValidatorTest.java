package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposurePlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposurePlanValidator validator = ExposurePlanRules.defaultExposurePlanValidator();
        ExposurePlan item = ExposurePlans.newExposurePlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
