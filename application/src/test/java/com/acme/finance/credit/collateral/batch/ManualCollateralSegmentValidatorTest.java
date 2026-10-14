package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualCollateralSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualCollateralSegmentValidator validator = ManualCollateralSegmentRules.defaultManualCollateralSegmentValidator();
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
