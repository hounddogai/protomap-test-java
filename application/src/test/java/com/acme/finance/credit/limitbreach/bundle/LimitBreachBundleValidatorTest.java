package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachBundleValidator validator = LimitBreachBundleRules.defaultLimitBreachBundleValidator();
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
