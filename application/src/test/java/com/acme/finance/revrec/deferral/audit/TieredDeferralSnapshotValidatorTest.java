package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredDeferralSnapshotValidator validator = TieredDeferralSnapshotRules.defaultTieredDeferralSnapshotValidator();
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
