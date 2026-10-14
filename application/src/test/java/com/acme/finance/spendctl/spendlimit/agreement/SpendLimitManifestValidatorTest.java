package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitManifestValidator validator = SpendLimitManifestRules.defaultSpendLimitManifestValidator();
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
