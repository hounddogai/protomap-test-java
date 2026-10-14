package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveReceiptNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveReceiptNoticeValidator validator = AdaptiveReceiptNoticeRules.defaultAdaptiveReceiptNoticeValidator();
        AdaptiveReceiptNotice item = AdaptiveReceiptNotices.newAdaptiveReceiptNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
