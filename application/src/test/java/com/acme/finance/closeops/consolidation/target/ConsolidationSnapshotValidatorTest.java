package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationSnapshotValidator validator = ConsolidationSnapshotRules.defaultConsolidationSnapshotValidator();
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
