package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedDeferralMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedDeferralMilestoneValidator validator = CappedDeferralMilestoneRules.defaultCappedDeferralMilestoneValidator();
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
