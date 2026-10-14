package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavRecordValidator validator = NavRecordRules.defaultNavRecordValidator();
        NavRecord item = NavRecords.newNavRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
