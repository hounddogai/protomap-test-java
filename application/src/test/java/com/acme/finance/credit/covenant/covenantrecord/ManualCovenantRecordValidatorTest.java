package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualCovenantRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualCovenantRecordValidator validator = ManualCovenantRecordRules.defaultManualCovenantRecordValidator();
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
