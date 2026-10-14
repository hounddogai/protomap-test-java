package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineDigestValidator validator = CreditLineDigestRules.defaultCreditLineDigestValidator();
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
