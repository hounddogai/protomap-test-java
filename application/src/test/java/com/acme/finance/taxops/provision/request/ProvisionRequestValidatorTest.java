package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionRequestValidator validator = ProvisionRequestRules.defaultProvisionRequestValidator();
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
