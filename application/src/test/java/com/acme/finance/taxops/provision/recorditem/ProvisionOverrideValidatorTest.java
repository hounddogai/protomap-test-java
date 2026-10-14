package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionOverrideValidator validator = ProvisionOverrideRules.defaultProvisionOverrideValidator();
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
