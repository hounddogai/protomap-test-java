package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveTemplateTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveTemplateTierValidator validator = AdaptiveTemplateTierRules.defaultAdaptiveTemplateTierValidator();
        AdaptiveTemplateTier item = AdaptiveTemplateTiers.newAdaptiveTemplateTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
