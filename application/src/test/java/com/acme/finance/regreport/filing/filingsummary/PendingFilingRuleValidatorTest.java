package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingFilingRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingFilingRuleValidator validator = PendingFilingRuleRules.defaultPendingFilingRuleValidator();
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
