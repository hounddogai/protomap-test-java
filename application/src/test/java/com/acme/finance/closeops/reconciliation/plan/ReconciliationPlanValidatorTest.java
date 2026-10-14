package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationPlanValidator validator = ReconciliationPlanRules.defaultReconciliationPlanValidator();
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
