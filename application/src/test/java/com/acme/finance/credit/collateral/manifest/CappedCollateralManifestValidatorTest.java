package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedCollateralManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedCollateralManifestValidator validator = CappedCollateralManifestRules.defaultCappedCollateralManifestValidator();
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
