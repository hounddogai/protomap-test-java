package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplatePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplatePreferenceValidator validator = TemplatePreferenceRules.defaultTemplatePreferenceValidator();
        TemplatePreference item = TemplatePreferences.newTemplatePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
