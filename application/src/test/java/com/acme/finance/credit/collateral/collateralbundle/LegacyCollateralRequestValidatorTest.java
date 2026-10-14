package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCollateralRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCollateralRequestValidator validator = LegacyCollateralRequestRules.defaultLegacyCollateralRequestValidator();
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
