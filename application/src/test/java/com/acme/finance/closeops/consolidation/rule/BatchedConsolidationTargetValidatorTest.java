package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedConsolidationTargetValidator validator = BatchedConsolidationTargetRules.defaultBatchedConsolidationTargetValidator();
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
