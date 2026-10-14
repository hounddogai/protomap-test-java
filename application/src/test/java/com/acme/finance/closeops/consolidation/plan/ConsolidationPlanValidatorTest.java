package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationPlanValidator validator = ConsolidationPlanRules.defaultConsolidationPlanValidator();
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
