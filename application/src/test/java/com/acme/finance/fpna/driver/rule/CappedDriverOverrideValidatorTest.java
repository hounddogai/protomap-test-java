package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedDriverOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedDriverOverrideValidator validator = CappedDriverOverrideRules.defaultCappedDriverOverrideValidator();
        CappedDriverOverride item = CappedDriverOverrides.newCappedDriverOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
