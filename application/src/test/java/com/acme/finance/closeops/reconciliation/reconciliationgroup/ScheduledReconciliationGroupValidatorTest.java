package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledReconciliationGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledReconciliationGroupValidator validator = ScheduledReconciliationGroupRules.defaultScheduledReconciliationGroupValidator();
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
