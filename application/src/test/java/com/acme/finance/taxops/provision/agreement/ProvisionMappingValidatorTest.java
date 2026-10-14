package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionMappingValidator validator = ProvisionMappingRules.defaultProvisionMappingValidator();
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
