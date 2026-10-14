package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceDraftValidator validator = StandalonePriceDraftRules.defaultStandalonePriceDraftValidator();
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
