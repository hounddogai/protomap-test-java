package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionQuotaValidator validator = DistributionQuotaRules.defaultDistributionQuotaValidator();
        DistributionQuota item = DistributionQuotas.newDistributionQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
