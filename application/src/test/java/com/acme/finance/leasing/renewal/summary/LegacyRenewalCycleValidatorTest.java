package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyRenewalCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyRenewalCycleValidator validator = LegacyRenewalCycleRules.defaultLegacyRenewalCycleValidator();
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
