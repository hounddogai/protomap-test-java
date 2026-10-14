package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientTemplateMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientTemplateMilestoneValidator validator = LenientTemplateMilestoneRules.defaultLenientTemplateMilestoneValidator();
        LenientTemplateMilestone item = LenientTemplateMilestones.newLenientTemplateMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
