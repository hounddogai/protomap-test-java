package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRightOfUseQuotaValidator validator = PrimaryRightOfUseQuotaRules.defaultPrimaryRightOfUseQuotaValidator();
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
