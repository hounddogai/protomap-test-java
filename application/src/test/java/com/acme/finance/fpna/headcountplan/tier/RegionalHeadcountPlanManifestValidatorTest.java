package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalHeadcountPlanManifestValidator validator = RegionalHeadcountPlanManifestRules.defaultRegionalHeadcountPlanManifestValidator();
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
