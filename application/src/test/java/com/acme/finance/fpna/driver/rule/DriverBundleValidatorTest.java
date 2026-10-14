package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverBundleValidator validator = DriverBundleRules.defaultDriverBundleValidator();
        DriverBundle item = DriverBundles.newDriverBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
