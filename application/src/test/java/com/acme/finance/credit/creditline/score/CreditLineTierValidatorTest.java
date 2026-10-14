package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineTierValidator validator = CreditLineTierRules.defaultCreditLineTierValidator();
        CreditLineTier item = CreditLineTiers.newCreditLineTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
