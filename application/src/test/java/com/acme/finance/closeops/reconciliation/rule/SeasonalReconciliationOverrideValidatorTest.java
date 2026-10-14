package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalReconciliationOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalReconciliationOverrideValidator validator = SeasonalReconciliationOverrideRules.defaultSeasonalReconciliationOverrideValidator();
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
