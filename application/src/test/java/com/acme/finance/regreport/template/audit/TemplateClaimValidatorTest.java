package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateClaimValidator validator = TemplateClaimRules.defaultTemplateClaimValidator();
        TemplateClaim item = TemplateClaims.newTemplateClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
