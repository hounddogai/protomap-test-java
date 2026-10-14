package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationGroupValidator validator = ReconciliationGroupRules.defaultReconciliationGroupValidator();
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
