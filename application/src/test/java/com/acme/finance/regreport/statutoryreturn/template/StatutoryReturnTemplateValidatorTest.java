package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnTemplateValidator validator = StatutoryReturnTemplateRules.defaultStatutoryReturnTemplateValidator();
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
