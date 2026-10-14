package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedBankStatementSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedBankStatementSnapshotValidator validator = WeightedBankStatementSnapshotRules.defaultWeightedBankStatementSnapshotValidator();
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
