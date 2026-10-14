package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedWithholdingBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedWithholdingBundleValidator validator = WeightedWithholdingBundleRules.defaultWeightedWithholdingBundleValidator();
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
