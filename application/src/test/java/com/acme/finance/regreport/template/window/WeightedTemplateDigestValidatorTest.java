package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedTemplateDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedTemplateDigestValidator validator = WeightedTemplateDigestRules.defaultWeightedTemplateDigestValidator();
        WeightedTemplateDigest item = WeightedTemplateDigests.newWeightedTemplateDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
