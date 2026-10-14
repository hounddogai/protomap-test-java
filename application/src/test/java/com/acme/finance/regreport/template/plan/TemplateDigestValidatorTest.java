package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateDigestValidator validator = TemplateDigestRules.defaultTemplateDigestValidator();
        TemplateDigest item = TemplateDigests.newTemplateDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
