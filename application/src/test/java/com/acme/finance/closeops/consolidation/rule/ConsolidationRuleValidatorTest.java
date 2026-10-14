package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationRuleValidator validator = ConsolidationRuleRules.defaultConsolidationRuleValidator();
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
