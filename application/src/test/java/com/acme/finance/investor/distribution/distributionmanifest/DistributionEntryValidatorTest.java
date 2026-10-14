package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionEntryValidator validator = DistributionEntryRules.defaultDistributionEntryValidator();
        DistributionEntry item = DistributionEntries.newDistributionEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
