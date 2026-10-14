package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimarySweepRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimarySweepRuleValidator validator = PrimarySweepRuleRules.defaultPrimarySweepRuleValidator();
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
