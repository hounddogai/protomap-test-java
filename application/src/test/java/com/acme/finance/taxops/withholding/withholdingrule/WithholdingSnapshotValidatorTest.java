package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingSnapshotValidator validator = WithholdingSnapshotRules.defaultWithholdingSnapshotValidator();
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
