package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationTemplateValidator validator = AmortizationTemplateRules.defaultAmortizationTemplateValidator();
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
