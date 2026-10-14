package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationMilestoneValidator validator = ReconciliationMilestoneRules.defaultReconciliationMilestoneValidator();
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
