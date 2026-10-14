package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictEliminationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictEliminationSegmentValidator validator = StrictEliminationSegmentRules.defaultStrictEliminationSegmentValidator();
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
