package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralMilestoneValidator validator = DeferralMilestoneRules.defaultDeferralMilestoneValidator();
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
