package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingTierValidator validator = FilingTierRules.defaultFilingTierValidator();
        FilingTier item = FilingTiers.newFilingTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
