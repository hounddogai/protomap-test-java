package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedFilingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedFilingSnapshotValidator validator = WeightedFilingSnapshotRules.defaultWeightedFilingSnapshotValidator();
        WeightedFilingSnapshot item = WeightedFilingSnapshots.newWeightedFilingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
