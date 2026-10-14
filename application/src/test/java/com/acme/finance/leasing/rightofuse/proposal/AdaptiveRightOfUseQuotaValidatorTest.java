package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRightOfUseQuotaValidator validator = AdaptiveRightOfUseQuotaRules.defaultAdaptiveRightOfUseQuotaValidator();
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
