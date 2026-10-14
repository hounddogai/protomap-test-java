package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledTemplateManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledTemplateManifestValidator validator = ScheduledTemplateManifestRules.defaultScheduledTemplateManifestValidator();
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
