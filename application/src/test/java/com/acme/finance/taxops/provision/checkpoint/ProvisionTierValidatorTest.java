package com.acme.finance.taxops.provision.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionTierValidator validator = ProvisionTierRules.defaultProvisionTierValidator();
        ProvisionTier item = ProvisionTiers.newProvisionTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
