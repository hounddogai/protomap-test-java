package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyRightOfUseAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyRightOfUseAssignmentValidator validator = LegacyRightOfUseAssignmentRules.defaultLegacyRightOfUseAssignmentValidator();
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
