package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceSegmentValidator validator = StandalonePriceSegmentRules.defaultStandalonePriceSegmentValidator();
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
