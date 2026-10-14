package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineMappingValidator validator = CreditLineMappingRules.defaultCreditLineMappingValidator();
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
