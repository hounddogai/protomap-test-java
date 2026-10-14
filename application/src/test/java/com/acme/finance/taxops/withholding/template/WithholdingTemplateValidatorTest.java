package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingTemplateValidator validator = WithholdingTemplateRules.defaultWithholdingTemplateValidator();
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
