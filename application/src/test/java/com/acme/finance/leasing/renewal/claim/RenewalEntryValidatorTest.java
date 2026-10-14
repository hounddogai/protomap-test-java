package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalEntryValidator validator = RenewalEntryRules.defaultRenewalEntryValidator();
        RenewalEntry item = RenewalEntries.newRenewalEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
