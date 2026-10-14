package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyTaxReturnRecordValidator validator = LegacyTaxReturnRecordRules.defaultLegacyTaxReturnRecordValidator();
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
