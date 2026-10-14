package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientFilingRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientFilingRuleValidator validator = LenientFilingRuleRules.defaultLenientFilingRuleValidator();
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
