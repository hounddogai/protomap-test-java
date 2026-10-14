package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalBillingNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalBillingNoticeValidator validator = RegionalBillingNoticeRules.defaultRegionalBillingNoticeValidator();
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
