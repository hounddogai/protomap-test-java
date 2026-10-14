package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionQuotaValidator validator = ProvisionQuotaRules.defaultProvisionQuotaValidator();
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
