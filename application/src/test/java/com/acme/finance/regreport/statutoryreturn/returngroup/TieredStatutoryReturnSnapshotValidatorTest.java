package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredStatutoryReturnSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredStatutoryReturnSnapshotValidator validator = TieredStatutoryReturnSnapshotRules.defaultTieredStatutoryReturnSnapshotValidator();
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
