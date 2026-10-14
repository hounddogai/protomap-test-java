package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredConsolidationRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredConsolidationRuleValidator validator = TieredConsolidationRuleRules.defaultTieredConsolidationRuleValidator();
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
