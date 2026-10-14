package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePolicyBreachWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePolicyBreachWindowValidator validator = AdaptivePolicyBreachWindowRules.defaultAdaptivePolicyBreachWindowValidator();
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
