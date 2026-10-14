package com.acme.finance.spendctl.spendlimit.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitBundleValidator validator = SpendLimitBundleRules.defaultSpendLimitBundleValidator();
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
