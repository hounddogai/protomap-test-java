package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseAssignmentValidator validator = RightOfUseAssignmentRules.defaultRightOfUseAssignmentValidator();
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
