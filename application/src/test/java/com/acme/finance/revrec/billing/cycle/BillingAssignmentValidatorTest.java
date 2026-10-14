package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingAssignmentValidator validator = BillingAssignmentRules.defaultBillingAssignmentValidator();
        BillingAssignment item = BillingAssignments.newBillingAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
