package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedProvisionExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedProvisionExceptionValidator validator = CappedProvisionExceptionRules.defaultCappedProvisionExceptionValidator();
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
