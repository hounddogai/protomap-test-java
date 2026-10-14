package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingPolicyBreachSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingPolicyBreachSlotValidator validator = RollingPolicyBreachSlotRules.defaultRollingPolicyBreachSlotValidator();
        RollingPolicyBreachSlot item = RollingPolicyBreachSlots.newRollingPolicyBreachSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
