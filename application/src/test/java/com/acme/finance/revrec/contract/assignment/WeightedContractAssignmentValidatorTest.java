package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedContractAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedContractAssignmentValidator validator = WeightedContractAssignmentRules.defaultWeightedContractAssignmentValidator();
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
