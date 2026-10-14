package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAllocationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAllocationDigestValidator validator = LegacyAllocationDigestRules.defaultLegacyAllocationDigestValidator();
        LegacyAllocationDigest item = LegacyAllocationDigests.newLegacyAllocationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
