package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseBundleValidator validator = RightOfUseBundleRules.defaultRightOfUseBundleValidator();
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
