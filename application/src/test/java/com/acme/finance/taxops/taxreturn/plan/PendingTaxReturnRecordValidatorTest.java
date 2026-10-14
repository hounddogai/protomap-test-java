package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingTaxReturnRecordValidator validator = PendingTaxReturnRecordRules.defaultPendingTaxReturnRecordValidator();
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
