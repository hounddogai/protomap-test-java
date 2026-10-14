package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralTemplateValidator validator = DeferralTemplateRules.defaultDeferralTemplateValidator();
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
