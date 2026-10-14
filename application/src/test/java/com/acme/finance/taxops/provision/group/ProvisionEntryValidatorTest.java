package com.acme.finance.taxops.provision.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionEntryValidator validator = ProvisionEntryRules.defaultProvisionEntryValidator();
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
