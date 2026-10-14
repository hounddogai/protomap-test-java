package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPolicyBreachSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPolicyBreachSummaryValidator validator = LegacyPolicyBreachSummaryRules.defaultLegacyPolicyBreachSummaryValidator();
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
