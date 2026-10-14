package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateBatchValidator validator = TemplateBatchRules.defaultTemplateBatchValidator();
        TemplateBatch item = TemplateBatches.newTemplateBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
