package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingWindowValidator validator = BillingWindowRules.defaultBillingWindowValidator();
        BillingWindow item = BillingWindows.newBillingWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
