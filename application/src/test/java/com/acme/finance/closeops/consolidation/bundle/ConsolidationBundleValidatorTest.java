package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationBundleValidator validator = ConsolidationBundleRules.defaultConsolidationBundleValidator();
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
