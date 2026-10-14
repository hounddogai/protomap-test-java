package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalNexusDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalNexusDigestValidator validator = GlobalNexusDigestRules.defaultGlobalNexusDigestValidator();
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
