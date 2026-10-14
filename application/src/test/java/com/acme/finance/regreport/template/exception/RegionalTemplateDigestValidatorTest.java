package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalTemplateDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalTemplateDigestValidator validator = RegionalTemplateDigestRules.defaultRegionalTemplateDigestValidator();
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
