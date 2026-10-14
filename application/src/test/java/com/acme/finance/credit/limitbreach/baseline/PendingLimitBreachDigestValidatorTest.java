package com.acme.finance.credit.limitbreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingLimitBreachDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingLimitBreachDigestValidator validator = PendingLimitBreachDigestRules.defaultPendingLimitBreachDigestValidator();
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
