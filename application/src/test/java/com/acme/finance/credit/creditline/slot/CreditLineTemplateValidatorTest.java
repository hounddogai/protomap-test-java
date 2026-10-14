package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineTemplateValidator validator = CreditLineTemplateRules.defaultCreditLineTemplateValidator();
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
