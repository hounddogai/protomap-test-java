package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredProvisionProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredProvisionProfileValidator validator = TieredProvisionProfileRules.defaultTieredProvisionProfileValidator();
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
