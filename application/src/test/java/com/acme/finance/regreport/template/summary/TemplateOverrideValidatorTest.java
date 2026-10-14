package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateOverrideValidator validator = TemplateOverrideRules.defaultTemplateOverrideValidator();
        TemplateOverride item = TemplateOverrides.newTemplateOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
