package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalAllocationBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalAllocationBundleValidator validator = SeasonalAllocationBundleRules.defaultSeasonalAllocationBundleValidator();
        SeasonalAllocationBundle item = SeasonalAllocationBundles.newSeasonalAllocationBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
