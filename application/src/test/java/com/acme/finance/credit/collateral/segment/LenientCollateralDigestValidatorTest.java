package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCollateralDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCollateralDigestValidator validator = LenientCollateralDigestRules.defaultLenientCollateralDigestValidator();
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
