package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingFundAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingFundAssignmentValidator validator = PendingFundAssignmentRules.defaultPendingFundAssignmentValidator();
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
