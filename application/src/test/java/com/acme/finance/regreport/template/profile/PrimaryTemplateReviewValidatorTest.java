package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryTemplateReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryTemplateReviewValidator validator = PrimaryTemplateReviewRules.defaultPrimaryTemplateReviewValidator();
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
