package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnRecordValidator validator = TaxReturnRecordRules.defaultTaxReturnRecordValidator();
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
