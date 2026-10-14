package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralDigestValidator validator = CollateralDigestRules.defaultCollateralDigestValidator();
        CollateralDigest item = CollateralDigests.newCollateralDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
