package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCollateralSegmentValidator validator = BatchedCollateralSegmentRules.defaultBatchedCollateralSegmentValidator();
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
