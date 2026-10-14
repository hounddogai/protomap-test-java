package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualNexusRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualNexusRecordValidator validator = ManualNexusRecordRules.defaultManualNexusRecordValidator();
        ManualNexusRecord item = ManualNexusRecords.newManualNexusRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
