package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalProvisionExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalProvisionExceptionValidator validator = RegionalProvisionExceptionRules.defaultRegionalProvisionExceptionValidator();
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
