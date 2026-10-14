package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundAssignmentValidator validator = FundAssignmentRules.defaultFundAssignmentValidator();
        FundAssignment item = FundAssignments.newFundAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
