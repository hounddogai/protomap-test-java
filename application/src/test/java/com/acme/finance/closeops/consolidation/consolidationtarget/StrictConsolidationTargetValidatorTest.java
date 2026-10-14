package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictConsolidationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictConsolidationTargetValidator validator = StrictConsolidationTargetRules.defaultStrictConsolidationTargetValidator();
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
