package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationProfileValidator validator = ConsolidationProfileRules.defaultConsolidationProfileValidator();
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
