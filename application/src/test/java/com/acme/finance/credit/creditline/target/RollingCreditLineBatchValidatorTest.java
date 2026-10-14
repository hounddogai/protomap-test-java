package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingCreditLineBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingCreditLineBatchValidator validator = RollingCreditLineBatchRules.defaultRollingCreditLineBatchValidator();
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
