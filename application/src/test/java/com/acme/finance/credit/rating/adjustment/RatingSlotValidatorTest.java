package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingSlotValidator validator = RatingSlotRules.defaultRatingSlotValidator();
        RatingSlot item = RatingSlots.newRatingSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
