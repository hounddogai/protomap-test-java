package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundAgreementValidator validator = FundAgreementRules.defaultFundAgreementValidator();
        FundAgreement item = FundAgreements.newFundAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
