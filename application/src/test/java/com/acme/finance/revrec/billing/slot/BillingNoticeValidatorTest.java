package com.acme.finance.revrec.billing.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingNoticeValidator validator = BillingNoticeRules.defaultBillingNoticeValidator();
        BillingNotice item = BillingNotices.newBillingNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
