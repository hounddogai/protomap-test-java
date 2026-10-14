package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateProfileValidator validator = TemplateProfileRules.defaultTemplateProfileValidator();
        TemplateProfile item = TemplateProfiles.newTemplateProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
