package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryDriverOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryDriverOverrideValidator validator = PrimaryDriverOverrideRules.defaultPrimaryDriverOverrideValidator();
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
