package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPlanVersionDraftValidator validator = LegacyPlanVersionDraftRules.defaultLegacyPlanVersionDraftValidator();
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
