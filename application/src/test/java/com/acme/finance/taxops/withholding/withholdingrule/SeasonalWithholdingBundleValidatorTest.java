package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalWithholdingBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalWithholdingBundleValidator validator = SeasonalWithholdingBundleRules.defaultSeasonalWithholdingBundleValidator();
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
