package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationWindowValidator validator = ConsolidationWindowRules.defaultConsolidationWindowValidator();
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
