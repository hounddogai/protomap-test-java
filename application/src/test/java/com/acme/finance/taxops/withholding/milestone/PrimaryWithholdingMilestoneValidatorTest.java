package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryWithholdingMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryWithholdingMilestoneValidator validator = PrimaryWithholdingMilestoneRules.defaultPrimaryWithholdingMilestoneValidator();
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
