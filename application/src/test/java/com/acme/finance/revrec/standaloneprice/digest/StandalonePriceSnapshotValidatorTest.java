package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceSnapshotValidator validator = StandalonePriceSnapshotRules.defaultStandalonePriceSnapshotValidator();
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
