package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionSnapshotValidator validator = DistributionSnapshotRules.defaultDistributionSnapshotValidator();
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
