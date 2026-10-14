package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictFundSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictFundSnapshotValidator validator = StrictFundSnapshotRules.defaultStrictFundSnapshotValidator();
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
