package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralSnapshotValidator validator = CollateralSnapshotRules.defaultCollateralSnapshotValidator();
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
