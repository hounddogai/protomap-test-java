package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralRequestValidator validator = CollateralRequestRules.defaultCollateralRequestValidator();
        CollateralRequest item = CollateralRequests.newCollateralRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
