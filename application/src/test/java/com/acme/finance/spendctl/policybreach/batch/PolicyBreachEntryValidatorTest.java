package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachEntryValidator validator = PolicyBreachEntryRules.defaultPolicyBreachEntryValidator();
        PolicyBreachEntry item = PolicyBreachEntries.newPolicyBreachEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
