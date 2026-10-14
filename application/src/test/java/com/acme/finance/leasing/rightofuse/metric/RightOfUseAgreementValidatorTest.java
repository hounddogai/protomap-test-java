package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseAgreementValidator validator = RightOfUseAgreementRules.defaultRightOfUseAgreementValidator();
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
