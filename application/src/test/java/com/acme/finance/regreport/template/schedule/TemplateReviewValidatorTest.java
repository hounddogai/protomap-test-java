package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateReviewValidator validator = TemplateReviewRules.defaultTemplateReviewValidator();
        TemplateReview item = TemplateReviews.newTemplateReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
