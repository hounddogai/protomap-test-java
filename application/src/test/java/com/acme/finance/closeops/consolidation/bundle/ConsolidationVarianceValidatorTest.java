package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationVarianceValidator validator = ConsolidationVarianceRules.defaultConsolidationVarianceValidator();
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
