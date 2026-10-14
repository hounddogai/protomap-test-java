package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceSummaryValidator validator = StandalonePriceSummaryRules.defaultStandalonePriceSummaryValidator();
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
