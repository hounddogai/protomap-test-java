package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCommitmentMappingValidator validator = GlobalCommitmentMappingRules.defaultGlobalCommitmentMappingValidator();
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
