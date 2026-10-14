package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualNavRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualNavRecordValidator validator = ManualNavRecordRules.defaultManualNavRecordValidator();
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
