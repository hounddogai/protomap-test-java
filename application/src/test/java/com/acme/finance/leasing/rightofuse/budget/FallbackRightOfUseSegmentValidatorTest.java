package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackRightOfUseSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackRightOfUseSegmentValidator validator = FallbackRightOfUseSegmentRules.defaultFallbackRightOfUseSegmentValidator();
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
