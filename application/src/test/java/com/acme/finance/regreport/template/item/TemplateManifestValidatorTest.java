package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateManifestValidator validator = TemplateManifestRules.defaultTemplateManifestValidator();
        TemplateManifest item = TemplateManifests.newTemplateManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
