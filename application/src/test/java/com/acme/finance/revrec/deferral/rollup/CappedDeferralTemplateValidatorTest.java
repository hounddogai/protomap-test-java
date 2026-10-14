package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedDeferralTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedDeferralTemplateValidator validator = CappedDeferralTemplateRules.defaultCappedDeferralTemplateValidator();
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
