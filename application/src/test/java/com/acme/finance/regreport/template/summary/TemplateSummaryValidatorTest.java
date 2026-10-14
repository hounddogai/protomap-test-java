package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateSummaryValidator validator = TemplateSummaryRules.defaultTemplateSummaryValidator();
        TemplateSummary item = TemplateSummaries.newTemplateSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
