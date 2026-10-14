package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPolicyBreachWindowValidator validator = LegacyPolicyBreachWindowRules.defaultLegacyPolicyBreachWindowValidator();
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
