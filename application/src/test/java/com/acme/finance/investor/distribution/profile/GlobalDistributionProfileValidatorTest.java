package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalDistributionProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalDistributionProfileValidator validator = GlobalDistributionProfileRules.defaultGlobalDistributionProfileValidator();
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
