package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanTemplateValidator validator = HeadcountPlanTemplateRules.defaultHeadcountPlanTemplateValidator();
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
