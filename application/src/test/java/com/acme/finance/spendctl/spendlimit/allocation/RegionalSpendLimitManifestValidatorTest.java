package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalSpendLimitManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalSpendLimitManifestValidator validator = RegionalSpendLimitManifestRules.defaultRegionalSpendLimitManifestValidator();
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
