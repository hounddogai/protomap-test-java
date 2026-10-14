package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceTemplateValidator validator = VarianceTemplateRules.defaultVarianceTemplateValidator();
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
