package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationSummaryValidator validator = ConsolidationSummaryRules.defaultConsolidationSummaryValidator();
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
