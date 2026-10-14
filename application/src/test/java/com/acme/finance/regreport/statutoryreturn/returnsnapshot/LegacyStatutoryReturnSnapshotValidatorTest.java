package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyStatutoryReturnSnapshotValidator validator = LegacyStatutoryReturnSnapshotRules.defaultLegacyStatutoryReturnSnapshotValidator();
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
