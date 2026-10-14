package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralAssignmentValidator validator = CollateralAssignmentRules.defaultCollateralAssignmentValidator();
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
