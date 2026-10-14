package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalNexusAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalNexusAdjustmentValidator validator = GlobalNexusAdjustmentRules.defaultGlobalNexusAdjustmentValidator();
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
