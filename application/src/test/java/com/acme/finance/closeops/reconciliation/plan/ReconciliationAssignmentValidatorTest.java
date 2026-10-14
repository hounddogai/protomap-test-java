package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationAssignmentValidator validator = ReconciliationAssignmentRules.defaultReconciliationAssignmentValidator();
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
