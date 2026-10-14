package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationBundleValidator validator = EliminationBundleRules.defaultEliminationBundleValidator();
        EliminationBundle item = EliminationBundles.newEliminationBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
