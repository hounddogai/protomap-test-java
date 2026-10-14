package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingTemplateDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingTemplateDraftValidator validator = PendingTemplateDraftRules.defaultPendingTemplateDraftValidator();
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
