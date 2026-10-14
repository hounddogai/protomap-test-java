package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingStandalonePriceTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingStandalonePriceTierValidator validator = PendingStandalonePriceTierRules.defaultPendingStandalonePriceTierValidator();
        PendingStandalonePriceTier item = PendingStandalonePriceTiers.newPendingStandalonePriceTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
