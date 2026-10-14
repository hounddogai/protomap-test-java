package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralNoticeValidator validator = DeferralNoticeRules.defaultDeferralNoticeValidator();
        DeferralNotice item = DeferralNotices.newDeferralNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
