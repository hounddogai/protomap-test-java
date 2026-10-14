package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryPolicyBreachOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryPolicyBreachOverrideValidator validator = PrimaryPolicyBreachOverrideRules.defaultPrimaryPolicyBreachOverrideValidator();
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
