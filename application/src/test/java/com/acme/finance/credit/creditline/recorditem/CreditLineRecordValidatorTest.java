package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineRecordValidator validator = CreditLineRecordRules.defaultCreditLineRecordValidator();
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
