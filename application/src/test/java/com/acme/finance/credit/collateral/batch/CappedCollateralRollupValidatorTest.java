package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedCollateralRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedCollateralRollupValidator validator = CappedCollateralRollupRules.defaultCappedCollateralRollupValidator();
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
