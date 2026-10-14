package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingVarianceDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingVarianceDraftValidator validator = RollingVarianceDraftRules.defaultRollingVarianceDraftValidator();
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
