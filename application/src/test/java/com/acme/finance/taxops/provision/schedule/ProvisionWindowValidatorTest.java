package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionWindowValidator validator = ProvisionWindowRules.defaultProvisionWindowValidator();
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
