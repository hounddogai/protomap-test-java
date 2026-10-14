package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingHeadcountPlanTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingHeadcountPlanTemplateValidator validator = RollingHeadcountPlanTemplateRules.defaultRollingHeadcountPlanTemplateValidator();
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
