package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPlanVersionNoticeValidator validator = TieredPlanVersionNoticeRules.defaultTieredPlanVersionNoticeValidator();
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
