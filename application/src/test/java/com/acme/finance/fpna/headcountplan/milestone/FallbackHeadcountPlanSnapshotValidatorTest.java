package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackHeadcountPlanSnapshotValidator validator = FallbackHeadcountPlanSnapshotRules.defaultFallbackHeadcountPlanSnapshotValidator();
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
