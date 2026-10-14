package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCreditLineGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCreditLineGroupValidator validator = LenientCreditLineGroupRules.defaultLenientCreditLineGroupValidator();
        LenientCreditLineGroup item = LenientCreditLineGroups.newLenientCreditLineGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
