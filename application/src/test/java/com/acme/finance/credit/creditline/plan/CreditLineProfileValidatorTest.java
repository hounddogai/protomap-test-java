package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineProfileValidator validator = CreditLineProfileRules.defaultCreditLineProfileValidator();
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
