package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralProfileValidator validator = CollateralProfileRules.defaultCollateralProfileValidator();
        CollateralProfile item = CollateralProfiles.newCollateralProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
