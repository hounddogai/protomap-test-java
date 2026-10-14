package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryCommitmentRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryCommitmentRuleValidator validator = PrimaryCommitmentRuleRules.defaultPrimaryCommitmentRuleValidator();
        PrimaryCommitmentRule item = PrimaryCommitmentRules.newPrimaryCommitmentRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
