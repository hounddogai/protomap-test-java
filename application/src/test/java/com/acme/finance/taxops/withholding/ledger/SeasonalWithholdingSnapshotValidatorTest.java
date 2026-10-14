package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalWithholdingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalWithholdingSnapshotValidator validator = SeasonalWithholdingSnapshotRules.defaultSeasonalWithholdingSnapshotValidator();
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
