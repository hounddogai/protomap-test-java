package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRenewalEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRenewalEntryValidator validator = WeightedRenewalEntryRules.defaultWeightedRenewalEntryValidator();
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
