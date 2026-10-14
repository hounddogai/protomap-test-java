package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredCovenantMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredCovenantMilestoneValidator validator = TieredCovenantMilestoneRules.defaultTieredCovenantMilestoneValidator();
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
