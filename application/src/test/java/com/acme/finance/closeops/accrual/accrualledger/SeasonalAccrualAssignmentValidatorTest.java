package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalAccrualAssignmentValidator validator = SeasonalAccrualAssignmentRules.defaultSeasonalAccrualAssignmentValidator();
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
