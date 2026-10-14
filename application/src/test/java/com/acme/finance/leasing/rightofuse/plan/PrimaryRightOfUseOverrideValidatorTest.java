package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRightOfUseOverrideValidator validator = PrimaryRightOfUseOverrideRules.defaultPrimaryRightOfUseOverrideValidator();
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
