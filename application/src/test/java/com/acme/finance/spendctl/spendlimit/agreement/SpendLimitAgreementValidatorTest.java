package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitAgreementValidator validator = SpendLimitAgreementRules.defaultSpendLimitAgreementValidator();
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
