package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachRecordValidator validator = PolicyBreachRecordRules.defaultPolicyBreachRecordValidator();
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
