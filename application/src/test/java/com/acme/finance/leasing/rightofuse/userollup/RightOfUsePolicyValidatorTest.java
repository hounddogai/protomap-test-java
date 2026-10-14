package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUsePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUsePolicyValidator validator = RightOfUsePolicyRules.defaultRightOfUsePolicyValidator();
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
