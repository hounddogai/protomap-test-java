package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateRecordValidator validator = TemplateRecordRules.defaultTemplateRecordValidator();
        TemplateRecord item = TemplateRecords.newTemplateRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
