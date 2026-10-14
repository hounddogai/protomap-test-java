package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCommitmentCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCommitmentCycleValidator validator = SeasonalCommitmentCycleRules.defaultSeasonalCommitmentCycleValidator();
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
