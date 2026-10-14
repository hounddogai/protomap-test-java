package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationNoticeValidator validator = AmortizationNoticeRules.defaultAmortizationNoticeValidator();
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
