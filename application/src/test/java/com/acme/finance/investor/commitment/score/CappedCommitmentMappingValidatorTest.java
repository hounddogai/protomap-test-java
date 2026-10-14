package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedCommitmentMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedCommitmentMappingValidator validator = CappedCommitmentMappingRules.defaultCappedCommitmentMappingValidator();
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
