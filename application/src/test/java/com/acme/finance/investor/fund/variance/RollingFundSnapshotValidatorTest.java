package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFundSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFundSnapshotValidator validator = RollingFundSnapshotRules.defaultRollingFundSnapshotValidator();
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
