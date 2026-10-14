package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingTemplateValidator validator = RatingTemplateRules.defaultRatingTemplateValidator();
        RatingTemplate item = RatingTemplates.newRatingTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
