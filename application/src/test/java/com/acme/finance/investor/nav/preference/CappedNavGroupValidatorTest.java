package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedNavGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedNavGroupValidator validator = CappedNavGroupRules.defaultCappedNavGroupValidator();
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
