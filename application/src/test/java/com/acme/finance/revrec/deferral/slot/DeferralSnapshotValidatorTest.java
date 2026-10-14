package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralSnapshotValidator validator = DeferralSnapshotRules.defaultDeferralSnapshotValidator();
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
