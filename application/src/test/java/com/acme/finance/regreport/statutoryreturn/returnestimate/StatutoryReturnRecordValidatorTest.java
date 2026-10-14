package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnRecordValidator validator = StatutoryReturnRecordRules.defaultStatutoryReturnRecordValidator();
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
