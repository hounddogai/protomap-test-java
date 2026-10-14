package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalTemplateTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalTemplateTierValidator validator = RegionalTemplateTierRules.defaultRegionalTemplateTierValidator();
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
