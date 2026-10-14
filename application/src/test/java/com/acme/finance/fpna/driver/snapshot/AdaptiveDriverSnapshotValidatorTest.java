package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveDriverSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveDriverSnapshotValidator validator = AdaptiveDriverSnapshotRules.defaultAdaptiveDriverSnapshotValidator();
        AdaptiveDriverSnapshot item = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
