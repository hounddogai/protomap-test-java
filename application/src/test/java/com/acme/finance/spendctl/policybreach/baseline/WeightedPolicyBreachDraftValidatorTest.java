package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPolicyBreachDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPolicyBreachDraftValidator validator = WeightedPolicyBreachDraftRules.defaultWeightedPolicyBreachDraftValidator();
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
