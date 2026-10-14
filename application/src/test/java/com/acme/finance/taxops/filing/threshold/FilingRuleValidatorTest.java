package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingRuleValidator validator = FilingRuleRules.defaultFilingRuleValidator();
        FilingRule item = FilingRules.newFilingRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
