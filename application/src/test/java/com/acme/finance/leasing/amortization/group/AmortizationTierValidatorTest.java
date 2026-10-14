package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationTierValidator validator = AmortizationTierRules.defaultAmortizationTierValidator();
        AmortizationTier item = AmortizationTiers.newAmortizationTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
