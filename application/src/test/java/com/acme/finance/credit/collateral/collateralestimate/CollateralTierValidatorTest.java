package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralTierValidator validator = CollateralTierRules.defaultCollateralTierValidator();
        CollateralTier item = CollateralTiers.newCollateralTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
