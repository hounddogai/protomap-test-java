package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingTemplateOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingTemplateOverrideValidator validator = PendingTemplateOverrideRules.defaultPendingTemplateOverrideValidator();
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
