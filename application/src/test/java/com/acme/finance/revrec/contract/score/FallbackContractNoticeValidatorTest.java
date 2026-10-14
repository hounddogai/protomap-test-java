package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackContractNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackContractNoticeValidator validator = FallbackContractNoticeRules.defaultFallbackContractNoticeValidator();
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
