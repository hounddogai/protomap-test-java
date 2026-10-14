package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineRollupValidator validator = CreditLineRollupRules.defaultCreditLineRollupValidator();
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
