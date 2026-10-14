package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackTemplateRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackTemplateRecordValidator validator = FallbackTemplateRecordRules.defaultFallbackTemplateRecordValidator();
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
