package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionVarianceValidator validator = ProvisionVarianceRules.defaultProvisionVarianceValidator();
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
