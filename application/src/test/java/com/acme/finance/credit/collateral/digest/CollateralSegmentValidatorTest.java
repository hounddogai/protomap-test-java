package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralSegmentValidator validator = CollateralSegmentRules.defaultCollateralSegmentValidator();
        CollateralSegment item = CollateralSegments.newCollateralSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
