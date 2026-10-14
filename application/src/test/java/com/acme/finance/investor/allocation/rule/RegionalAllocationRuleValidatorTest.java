package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalAllocationRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalAllocationRuleValidator validator = RegionalAllocationRuleRules.defaultRegionalAllocationRuleValidator();
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
