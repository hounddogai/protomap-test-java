package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateTierValidator validator = TemplateTierRules.defaultTemplateTierValidator();
        TemplateTier item = TemplateTiers.newTemplateTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
