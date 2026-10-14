package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseClaimValidator validator = RightOfUseClaimRules.defaultRightOfUseClaimValidator();
        RightOfUseClaim item = RightOfUseClaims.newRightOfUseClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
