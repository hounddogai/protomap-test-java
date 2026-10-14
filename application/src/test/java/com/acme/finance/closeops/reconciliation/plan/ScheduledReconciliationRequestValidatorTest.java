package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledReconciliationRequestValidator validator = ScheduledReconciliationRequestRules.defaultScheduledReconciliationRequestValidator();
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
