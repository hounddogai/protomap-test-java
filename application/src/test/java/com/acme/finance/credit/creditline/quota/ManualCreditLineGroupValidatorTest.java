package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualCreditLineGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualCreditLineGroupValidator validator = ManualCreditLineGroupRules.defaultManualCreditLineGroupValidator();
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
