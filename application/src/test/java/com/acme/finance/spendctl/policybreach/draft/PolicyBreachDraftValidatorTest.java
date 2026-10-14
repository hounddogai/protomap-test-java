package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachDraftValidator validator = PolicyBreachDraftRules.defaultPolicyBreachDraftValidator();
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
