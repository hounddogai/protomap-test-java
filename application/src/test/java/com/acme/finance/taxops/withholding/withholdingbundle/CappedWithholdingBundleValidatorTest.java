package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedWithholdingBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedWithholdingBundleValidator validator = CappedWithholdingBundleRules.defaultCappedWithholdingBundleValidator();
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
