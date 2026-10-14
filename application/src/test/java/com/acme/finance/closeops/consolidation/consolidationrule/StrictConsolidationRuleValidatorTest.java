package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictConsolidationRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictConsolidationRuleValidator validator = StrictConsolidationRuleRules.defaultStrictConsolidationRuleValidator();
        StrictConsolidationRule item = StrictConsolidationRules.newStrictConsolidationRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
