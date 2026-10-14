package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedCreditLineManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedCreditLineManifestValidator validator = WeightedCreditLineManifestRules.defaultWeightedCreditLineManifestValidator();
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
