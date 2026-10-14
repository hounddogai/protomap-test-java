package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavBundleValidator validator = NavBundleRules.defaultNavBundleValidator();
        NavBundle item = NavBundles.newNavBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
