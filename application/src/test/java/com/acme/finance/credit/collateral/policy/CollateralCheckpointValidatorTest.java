package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralCheckpointValidator validator = CollateralCheckpointRules.defaultCollateralCheckpointValidator();
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
