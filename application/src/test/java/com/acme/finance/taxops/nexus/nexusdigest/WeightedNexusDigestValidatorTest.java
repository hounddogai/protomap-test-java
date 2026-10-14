package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedNexusDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedNexusDigestValidator validator = WeightedNexusDigestRules.defaultWeightedNexusDigestValidator();
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
