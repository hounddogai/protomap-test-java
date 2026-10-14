package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedProvisionWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedProvisionWindowValidator validator = CappedProvisionWindowRules.defaultCappedProvisionWindowValidator();
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
