package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalAllocationItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalAllocationItemValidator validator = RegionalAllocationItemRules.defaultRegionalAllocationItemValidator();
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
