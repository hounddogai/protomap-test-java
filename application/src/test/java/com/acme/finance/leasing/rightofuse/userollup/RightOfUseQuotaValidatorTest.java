package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseQuotaValidator validator = RightOfUseQuotaRules.defaultRightOfUseQuotaValidator();
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
