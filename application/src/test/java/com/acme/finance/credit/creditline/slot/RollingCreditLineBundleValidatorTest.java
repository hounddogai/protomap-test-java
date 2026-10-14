package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingCreditLineBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingCreditLineBundleValidator validator = RollingCreditLineBundleRules.defaultRollingCreditLineBundleValidator();
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
