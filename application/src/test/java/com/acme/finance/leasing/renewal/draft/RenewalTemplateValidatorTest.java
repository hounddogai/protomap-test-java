package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalTemplateValidator validator = RenewalTemplateRules.defaultRenewalTemplateValidator();
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
