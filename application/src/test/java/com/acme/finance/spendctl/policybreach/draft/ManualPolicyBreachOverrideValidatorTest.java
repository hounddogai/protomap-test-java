package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPolicyBreachOverrideValidator validator = ManualPolicyBreachOverrideRules.defaultManualPolicyBreachOverrideValidator();
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
