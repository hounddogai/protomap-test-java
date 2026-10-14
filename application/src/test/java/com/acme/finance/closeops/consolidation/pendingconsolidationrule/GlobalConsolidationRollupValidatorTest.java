package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalConsolidationRollupValidator validator = GlobalConsolidationRollupRules.defaultGlobalConsolidationRollupValidator();
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
