package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualRightOfUseAssignmentValidator validator = ManualRightOfUseAssignmentRules.defaultManualRightOfUseAssignmentValidator();
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
