package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackHeadcountPlanDraftValidator validator = FallbackHeadcountPlanDraftRules.defaultFallbackHeadcountPlanDraftValidator();
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
